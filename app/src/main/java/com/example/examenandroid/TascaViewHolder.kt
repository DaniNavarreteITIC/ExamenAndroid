package com.example.examenandroid

import android.view.View
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class TascaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    private val tvNom: TextView = itemView.findViewById(R.id.tvNom)
    private val tvCategoria: TextView = itemView.findViewById(R.id.tvCategoria)
    private val tvData: TextView = itemView.findViewById(R.id.tvData)
    private val tvEstat: TextView = itemView.findViewById(R.id.tvEstat)

    fun renderitza(Tasca: Tasca) {
        val context = itemView.context
        tvNom.text = Tasca.nom
        tvCategoria.text = Tasca.categoria as CharSequence?
        tvData.text = Tasca.data
        tvEstat.text = Tasca.estat as CharSequence?

        val colorRes = when (Tasca.estat) {
            Estat.EnCurs -> R.color.enCurs
            Estat.NoComencada -> R.color.noComencada
            Estat.Finalitzada -> R.color.finalitzada
        }
        tvEstat.setTextColor(ContextCompat.getColor(context, colorRes))

        itemView.alpha = if (Tasca.estat is Estat.NoComencada) 0.5f else 1f
    }
}