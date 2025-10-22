package br.edu.fatecpg.approom.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.edu.fatecpg.approom.R
import br.edu.fatecpg.approom.model.User

class UsuarioAdapter(private val usuarios:List<User>, private val listener: OnUsuarioActionListener):
        RecyclerView.Adapter<UsuarioAdapter.ViewHolder>(){

    interface OnUsuarioActionListener {
        fun onRemover(user: User)
    }
    class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val txvNome = itemView.findViewById<TextView>(R.id.txv_nome)
        val txvSobrenome = itemView.findViewById<TextView>(R.id.txv_sobrenome)
        val btnRemover = itemView.findViewById<Button>(R.id.btn_remover)
        val id = itemView.findViewById<TextView>(R.id.txv_id)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_usuario, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val usuario = usuarios[position]
        holder.txvNome.text = usuario.firstName
        holder.txvSobrenome.text = usuario.lastName
        holder.id.text = usuario.id.toString()

        holder.btnRemover.setOnClickListener {
            listener.onRemover(usuario)
        }
    }

    override fun getItemCount(): Int {
        return usuarios.size
    }

}