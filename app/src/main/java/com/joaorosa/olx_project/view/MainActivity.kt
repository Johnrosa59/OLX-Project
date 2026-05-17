package com.joaorosa.olx_project.view

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.joaorosa.olx_project.R
import com.joaorosa.olx_project.databinding.ActivityMainBinding
import com.joaorosa.olx_project.presenter.IMainActivity
import com.joaorosa.olx_project.presenter.MainActivityPresenter

class MainActivity : AppCompatActivity(),
    IMainActivity {

    private val binding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    private lateinit var mainActivityPresenter: MainActivityPresenter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        mainActivityPresenter = MainActivityPresenter(this)

        binding.textCreateAccount.setOnClickListener {
            mainActivityPresenter.textClicked()
        }
    }
    override fun signUpOLX() {
        val intent = Intent(this, SignUpActivity::class.java)
        startActivity(intent)
    }
}