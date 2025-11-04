package com.simple.practice.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.simple.practice.data.model.DataModel
import com.simple.practice.data.model.TenderModel
import com.simple.practice.data.repository.TenderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TenderViewModel @Inject constructor(
    private val repository: TenderRepository
) : ViewModel() {
    private val _tenderState = MutableStateFlow<UiState>(UiState.Loading)
    val tenderState: StateFlow<UiState> = _tenderState

    init {
        fetchTenders()
    }

    private fun fetchTenders(){
        viewModelScope.launch {
            try {
                val response = repository.getTenders()
                if (response.isSuccessful){
                    val body = response.body()
                    _tenderState.value = if (body != null) {
                        UiState.Success(body.data ?: emptyList())
                    }else {
                        UiState.Error("Empty response")
                    }
                } else {
                    _tenderState.value = UiState.Error("Error: ${response.code()}")
                }

            }catch (e: Exception) {
                _tenderState.value = UiState.Error(e.localizedMessage ?: "Unknown Error")
            }
        }
    }
}

sealed class UiState{
    object Loading: UiState()
    data class Success(val tenders: List<DataModel>) : UiState()
    data class Error(val message: String) : UiState()
}