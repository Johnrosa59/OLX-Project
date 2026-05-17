package com.joaorosa.olx_project.presenter

class MainActivityPresenter (
    private val view: IMainActivity
) {

    fun textClicked(){
        view.signUpOLX()
    }
}