package com.mmfsin.copixuelascompose.presentation.menu

import com.mmfsin.copixuelascompose.presentation.core.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MenuViewModel @Inject constructor(

) : BaseViewModel<MenuStates>(MenuStates()) {

    init {

    }
}