package com.example.myapplication67.ui.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupWithNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication67.R
import com.example.myapplication67.data.localdatabase.room.entity.ForecastEntity
import com.example.myapplication67.databinding.FragmentForecastBinding
import com.example.myapplication67.databinding.FragmentForecastDetailBinding
import com.example.myapplication67.ui.adapter.UniversalRecyclerAdapter
import com.example.myapplication67.ui.util.ClickHelper
import com.example.myapplication67.ui.viewmodel.RoomViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
@AndroidEntryPoint
class ForecastFragment : Fragment(), ClickHelper {
   private lateinit var binding: FragmentForecastBinding
   private  val viewModel: RoomViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentForecastBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupToolbar()
        val city = arguments?.getString("cityName")
        lifecycleScope.launch {
            if (city!=null){
                binding.cityName=city
                viewModel.getAllForecast(city).collect {
                    val adapter = UniversalRecyclerAdapter(R.layout.forecast_rv_item,it,this@ForecastFragment)
                    binding.recyclerView.adapter=adapter
                    binding.recyclerView.layoutManager= LinearLayoutManager(context)
                }
            }

        }

    }

    override fun onClick(view: View, data: Any) {
        data as ForecastEntity
        val bundle= Bundle()
        bundle.putInt("id",data.id)
       findNavController().navigate(R.id.action_forecastFragment_to_forecastDetailFragment,bundle)
    }

    private fun setupToolbar() {
        (requireActivity() as AppCompatActivity).setSupportActionBar(binding.topAppBar)

        val navController = findNavController()
        val appBarConfiguration = AppBarConfiguration(navController.graph)

        binding.topAppBar.setupWithNavController(navController, appBarConfiguration)
        binding.topAppBar.setNavigationIconTint(resources.getColor(R.color.white))

    }


}