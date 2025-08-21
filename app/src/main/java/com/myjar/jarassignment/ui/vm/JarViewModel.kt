package com.myjar.jarassignment.ui.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myjar.jarassignment.createRetrofit
import com.myjar.jarassignment.data.model.ComputerItem
import com.myjar.jarassignment.data.model.ItemData
import com.myjar.jarassignment.data.repository.JarRepository
import com.myjar.jarassignment.data.repository.JarRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class JarViewModel : ViewModel() {

    private val _listStringData = MutableStateFlow<List<ComputerItem>>(emptyList())
    val listStringData: StateFlow<List<ComputerItem>>
        get() = _listStringData

    private val _llistStringData = MutableStateFlow<List<ItemData>>(emptyList())
    val llistStringData: StateFlow<List<ItemData>>
        get() = _llistStringData

    private val repository: JarRepository = JarRepositoryImpl(createRetrofit())

    //search function
    private val _searchQuery = MutableStateFlow("")
    val searchQuery : StateFlow<String> = _searchQuery

    fun updateSearchQuery(query:String){
        _searchQuery.value = query
    }

    //fetchData function is not collecting the flow

    fun fetchData() {
        viewModelScope.launch {
            repository.fetchResults().collect {
                result -> _listStringData.value = result
            }
        }
    }
}