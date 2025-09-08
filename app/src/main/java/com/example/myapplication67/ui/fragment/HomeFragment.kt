package com.example.myapplication67.ui.fragment

import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.RequiresApi
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.navOptions
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication67.R
import com.example.myapplication67.data.localdatabase.room.entity.LocationEntity
import com.example.myapplication67.data.model.WeatherApiResponse
import com.example.myapplication67.databinding.FragmentForecastDetailBinding
import com.example.myapplication67.databinding.FragmentHomeBinding
import com.example.myapplication67.ui.adapter.UniversalRecyclerAdapter
import com.example.myapplication67.ui.util.ApiResult
import com.example.myapplication67.ui.util.ClickHelper
import com.example.myapplication67.ui.util.getQueryTextChangeStateFlow
import com.example.myapplication67.ui.util.isNetworkAvailable
import com.example.myapplication67.ui.util.showSnackbar
import com.example.myapplication67.ui.util.toForecastEntity
import com.example.myapplication67.ui.viewmodel.HomeViewModel
import com.example.myapplication67.ui.viewmodel.RoomViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HomeFragment : Fragment(), ClickHelper {
    private lateinit var binding: FragmentHomeBinding
    private val viewmodel: HomeViewModel by viewModels()
    private val roomViewModel: RoomViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentHomeBinding.inflate(layoutInflater)
        return binding.root
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setSearchlistner()
        lifecycleScope.launch {

            viewmodel.apiResponse.collect {
                when(it){
                    is ApiResult.Error -> {
                        binding.progressOverlay.visibility= View.GONE
                        showSnackbar(it.errorMessage)
                    }
                    is ApiResult.Initial ->binding.progressOverlay.visibility= View.GONE
                    is ApiResult.Loading -> {
                        binding.progressOverlay.visibility= View.VISIBLE
                    }
                    is ApiResult.Success -> {
                      it.data as WeatherApiResponse
                        roomViewModel.deleteWeatherdeatil(it.data.city.name)
                            roomViewModel.saveWeatherDetails(it.data.toForecastEntity())
                        roomViewModel.saveLocation(it.data.city.name)
                        binding.searchView.setQuery("",true)
                        viewmodel.resetApiresponce()
                        val bundle = Bundle()
                        bundle.putString("cityName",it.data.city.name)
                        binding.progressOverlay.visibility= View.GONE
                        findNavController().navigate(R.id.action_homeFragment_to_forecastFragment,bundle)


                    }
                }

            }
        }


        lifecycleScope.launch {
            roomViewModel.getAllSavedLocation.collect {

                val adapter = UniversalRecyclerAdapter<LocationEntity>(R.layout.location_rv_item,it,this@HomeFragment)

                binding.recyclerView.adapter=adapter
                binding.recyclerView.layoutManager= LinearLayoutManager(context)



            }
        }









    }

    private fun setSearchlistner() {
        binding.searchView.getQueryTextChangeStateFlow()
            .debounce(550)
            .filter { it.isNotEmpty() }
            .distinctUntilChanged()
            .onEach { query ->
                if (isNetworkAvailable(requireContext())){
                    viewmodel.getWeatherDetails(query)
                }else{
                    showSnackbar("No Internet Please Select Any Saved Location")
                }

            }
            .launchIn(lifecycleScope)
    }

    override fun onClick(view: View, data: Any) {
        if (data is LocationEntity){

            if (isNetworkAvailable(requireContext())){
                viewmodel.getWeatherDetails(data.cityName)
            }else{
                showSnackbar("No Internet Showing Saved Data ")
                val bundle = Bundle()
                bundle.putString("cityName",data.cityName)
                findNavController().navigate(R.id.action_homeFragment_to_forecastFragment,bundle)
            }

        }

    }


}