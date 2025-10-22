package br.edu.fatecpg.approom.view

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.edu.fatecpg.approom.R
import br.edu.fatecpg.approom.adapter.UsuarioAdapter
import br.edu.fatecpg.approom.dao.UserDao
import br.edu.fatecpg.approom.db.AppDatabase
import br.edu.fatecpg.approom.model.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ListaUsuariosActivity : AppCompatActivity(R.layout.activity_lista_usuarios),
    UsuarioAdapter.OnUsuarioActionListener {

    private lateinit var recyclerView: RecyclerView
    private lateinit var userDao: UserDao


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        userDao = AppDatabase.getDatabase(applicationContext).userDao()

        recyclerView = findViewById(R.id.rv_usuarios)
        recyclerView.layoutManager = LinearLayoutManager(this)
        carregarUsuarios()
    }

    override fun onRemover(user: User) {
        excluirUsuario(user)
    }

    private fun excluirUsuario(user: User) {
        lifecycleScope.launch(Dispatchers.IO) {
            userDao.delete(user)

            withContext(Dispatchers.Main) {
                carregarUsuarios()
                Toast.makeText(applicationContext, "Usuário removido!", Toast.LENGTH_SHORT).show()
            }
        }
    }
    private fun carregarUsuarios() {
        lifecycleScope.launch(Dispatchers.IO) {
            val usuarios: List<User> = userDao.getAll()
            withContext(Dispatchers.Main) {
                val adapter = UsuarioAdapter(usuarios, this@ListaUsuariosActivity)
                recyclerView.adapter = adapter
            }
        }
    }
}