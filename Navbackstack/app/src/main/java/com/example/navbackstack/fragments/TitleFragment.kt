package com.example.navbackstack.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.navbackstack.R
import com.example.navbackstack.databinding.FragmentTitleBinding
import com.example.navbackstack.viewmodel.GameViewModel

/**
 * TitleFragment — Start destination.
 * The only action here is a standard push to GameFragment (no popUpTo needed).
 *
 * nav_graph action:
 *   <action
 *       android:id="@+id/action_title_to_game"
 *       app:destination="@id/gameFragment"/>
 */
class TitleFragment : Fragment() {

    private var _binding: FragmentTitleBinding? = null
    private val binding get() = _binding!!

    private val viewModel: GameViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTitleBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Reset game state whenever user returns to title
        viewModel.reset()

        binding.btnPlay.setOnClickListener {
            // Simple push — Title → Game
            findNavController().navigate(R.id.action_title_to_game)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
