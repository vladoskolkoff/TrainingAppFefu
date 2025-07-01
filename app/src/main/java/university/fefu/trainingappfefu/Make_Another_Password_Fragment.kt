package university.fefu.trainingappfefu

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import university.fefu.trainingappfefu.databinding.FragmentChangePasswordBinding

class Make_Another_Password_Fragment : Fragment() {
    private var _binding: FragmentChangePasswordBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChangePasswordBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val toolbar = view.findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbar)
        toolbar.setNavigationOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        binding.applyButton.setOnClickListener {
            val userId = requireContext()
                .getSharedPreferences("app_prefs", android.content.Context.MODE_PRIVATE)
                .getInt("user_id", -1)
            if (userId == -1) {
                return@setOnClickListener
            }

            val oldPassword = binding.EditOldPassword.text.toString()
            val newPassword = binding.EditNewPassword.text.toString()
            val repeatPassword = binding.EditRepeatPassword.text.toString()

            if (oldPassword.isBlank() || newPassword.isBlank() || repeatPassword.isBlank()) {
                return@setOnClickListener
            }

            if (newPassword != repeatPassword) {
                return@setOnClickListener
            }

            val db = (requireActivity().application as Activity_App).database

            viewLifecycleOwner.lifecycleScope.launch {
                val user = db.userDao().getUserById(userId)
                if (user == null) {
                    return@launch
                }

                if (user.password != oldPassword) {
                    return@launch
                }

                val updatedUser = user.copy(password = newPassword)
                db.userDao().update(updatedUser)
                parentFragmentManager.popBackStack()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
} 