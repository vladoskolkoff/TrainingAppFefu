package university.fefu.trainingappfefu

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import university.fefu.trainingappfefu.databinding.FragmentProfileEditBinding

class Edit_Profile_Fragment : Fragment() {
    private var _binding: FragmentProfileEditBinding? = null
    private val binding get() = _binding!!

    companion object {
        private const val CHANGE_PASSWORD_TAG = "CHANGE_PASSWORD_TAG"
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileEditBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onResume() {
        super.onResume()
        Log.d("FAB_DEBUG", "onResume ProfileEditFragment")
        (activity as? Main_Activity)?.binding?.fabNewActivity?.hide()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val userId = requireContext()
            .getSharedPreferences("app_prefs", android.content.Context.MODE_PRIVATE)
            .getInt("user_id", -1)

        if (userId == -1) {
            return
        }
        // для бд из последней лабы
        val db = (requireActivity().application as Activity_App).database


        viewLifecycleOwner.lifecycleScope.launch {
            val user = db.userDao().getUserById(userId)
            user?.let {
                binding.editLogin.setText(it.email)
                binding.editNickname.setText(it.name)
            }
        }

        binding.toolbar.findViewById<TextView>(R.id.save_button).setOnClickListener {
            val userId = requireContext()
                .getSharedPreferences("app_prefs", android.content.Context.MODE_PRIVATE)
                .getInt("user_id", -1)
            if (userId == -1) {
                return@setOnClickListener
            }

            val newEmail = binding.editLogin.text.toString().trim()
            val newName = binding.editNickname.text.toString().trim()

            if (newEmail.isEmpty()) {
                return@setOnClickListener
            }

            if (newName.isEmpty()) {
                return@setOnClickListener
            }

            val db = (requireActivity().application as Activity_App).database

            viewLifecycleOwner.lifecycleScope.launch {
                val user = db.userDao().getUserById(userId)
                if (user != null) {

                    val emailExists = db.userDao().isEmailExists(newEmail, userId)
                    if (emailExists > 0) {
                        return@launch
                    }

                    val nicknameExists = db.userDao().isNicknameExists(newName, userId)
                    if (nicknameExists > 0) {
                        return@launch
                    }

                    val updatedUser = user.copy(
                        email = newEmail,
                        name = newName
                    )
                    db.userDao().update(updatedUser)
                }
            }
        }

        binding.changePasswordButton.setOnClickListener {
            parentFragmentManager.beginTransaction().apply {
                setReorderingAllowed(true)
                replace(R.id.fragment_container, Make_Another_Password_Fragment(), CHANGE_PASSWORD_TAG)
                addToBackStack(null)
                commit()
            }
        }

        binding.logoutButton.setOnClickListener {
            requireContext().getSharedPreferences("app_prefs", android.content.Context.MODE_PRIVATE)
                .edit().remove("user_id").apply()

            val intent = android.content.Intent(requireContext(), Welcome_Activity::class.java)
            intent.flags = android.content.Intent.FLAG_ACTIVITY_NEW_TASK or android.content.Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            requireActivity().finish()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
} 