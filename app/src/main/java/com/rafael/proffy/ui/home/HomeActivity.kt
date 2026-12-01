package com.rafael.proffy.ui.home

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import com.rafael.proffy.R
import com.rafael.proffy.databinding.ActivityHomeBinding
import com.rafael.proffy.ui.login.LoginActivity
import com.rafael.proffy.ui.teacherList.TeacherListActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        supportActionBar?.hide()

        setupWindowInsets()
        setupListeners()
    }

    private fun setupWindowInsets() {
        // O cabeçalho roxo vai até o topo; só o conteúdo dele desce abaixo da status bar.
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            binding.headerContainer.updatePadding(top = systemBars.top)
            v.updatePadding(
                left = systemBars.left,
                right = systemBars.right,
                bottom = systemBars.bottom
            )
            insets
        }
    }

    private fun setupListeners() {
        binding.cardStudy.setOnClickListener {
            // Sem finish(): o botão voltar do sistema retorna para a Home.
            startActivity(Intent(this, TeacherListActivity::class.java))
        }

        binding.cardTeach.setOnClickListener {
            Toast.makeText(this, R.string.home_teach_soon, Toast.LENGTH_SHORT).show()
        }

        binding.buttonLogout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            startActivity(intent)
        }
    }
}
