package com.dap.supabase001

import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import com.dap.supabase001.ConexionService.ConexionServiceCajero
import com.dap.supabase001.databinding.FragmentInsertBinding
import com.dap.supabase001.model.CajeroViewModel
import com.dap.supabase001.model.ModelCajero
import io.ktor.utils.io.core.withMemory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.InputStream
import kotlin.getValue

class InsertFragment : Fragment() {
    var ext: String?=null
    var imputStream: InputStream?=null
    lateinit var getContent: ActivityResultLauncher<String>
    private val model: CajeroViewModel by activityViewModels()
    lateinit var binding: FragmentInsertBinding


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentInsertBinding.inflate(layoutInflater)
        //return inflater.inflate(R.layout.fragment_insert, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        getContent = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            binding.ivFoto.setImageURI(uri)
            imputStream = requireContext().contentResolver.openInputStream(uri!!)
            ext = requireContext().contentResolver.getType(uri)
        }
        evento()
    }

    fun capturaDatos(): ModelCajero{
        return ModelCajero(
            null,
            binding.etNombre.text.toString(),
            "",
            null,
            //binding.etImagen.text.toString()

        )
    }

    fun evento(){

        binding.btGuardar.setOnClickListener {
            lifecycleScope.launch {
                insert(capturaDatos())
            }
        }
        binding.ivFoto.setOnClickListener {
            getContent.launch("image/*")
        }
    }

    fun extension(ext:String):String{
        return when (ext){
            "image/jpeg" -> "jpg"
            "image/png" -> "png"
            "image/gif" -> "gif"
            else -> ""
        }
    }

    suspend fun insert(data: ModelCajero){
        data.cajimagen = data.cajnombre + "." + extension(ext.toString())
        withContext(Dispatchers.IO){
            ConexionServiceCajero.insertaSupabase(data)
            ConexionServiceCajero.storageInserta(imputStream, data.cajimagen)
            withContext(Dispatchers.Main){
                model.addCajero(data)
            }
        }
    }

}