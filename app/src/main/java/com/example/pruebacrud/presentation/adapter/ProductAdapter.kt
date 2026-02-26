package com.example.pruebacrud.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.pruebacrud.data.model.ProductModel
import com.example.pruebacrud.databinding.ItemsProductoBinding
import pe.pcs.libpcs.UtilsCommon
import pe.pcs.libpcs.UtilsCommon.formatFromDoubleToString


class ProductAdapter( private val Listener: IOnClickListener
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    private var lista = emptyList<ProductModel>()


    interface IOnClickListener {
        fun clickEditar(productModel: ProductModel)
        fun clickEliminar(productModel: ProductModel)

    }

    inner class ProductViewHolder(private val binding: ItemsProductoBinding) :
        RecyclerView.ViewHolder(binding.root) {

    fun enlazar(productModel: ProductModel) {
        binding.tvTitulo.text = productModel.descripcion
        binding.tvCodigoBarra.text = productModel.codigobarra
        binding.tvPrecio.text = formatFromDoubleToString(productModel.precio)

        binding.ibEditar.setOnClickListener {
            Listener.clickEditar(productModel)
        }

        binding.ibEliminar.setOnClickListener {
            Listener.clickEliminar(productModel)
        }

    }

}
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        return ProductViewHolder(ItemsProductoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.enlazar(lista[position])
    }

    override fun getItemCount(): Int {
        return lista.size
    }
    fun actualizarLista(lista: List<ProductModel>) {
        this.lista = lista
        notifyDataSetChanged()
    }
}
