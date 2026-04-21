package com.example.androidtrivia

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.core.view.MenuProvider
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.androidtrivia.databinding.FragmentGameWonBinding

/**
 * GameWonFragment — displayed when the player answers every question correctly.
 *
 * ═══════════════════════════════════════════════════════════════
 *  Exercise 09 — Implicit Intents: Sharing with ACTION_SEND
 *  All 5 TODOs from the exercise sheet are implemented below.
 * ═══════════════════════════════════════════════════════════════
 *
 *  TODO 01 │ Create Intent(Intent.ACTION_SEND)
 *  TODO 02 │ Set MIME type: .setType("text/plain")
 *  TODO 03 │ Add text payload: .putExtra(Intent.EXTRA_TEXT, …)
 *  TODO 04 │ resolveActivity() check — hide share icon if null
 *  TODO 05 │ when (itemId) { R.id.share -> shareSuccess() }
 */
class GameWonFragment : Fragment() {

    private var _binding: FragmentGameWonBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGameWonBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Read Safe Args (numCorrect, numQuestions) passed from GameFragment
        val args = GameWonFragmentArgs.fromBundle(requireArguments())
        binding.scoreText.text  = "${args.numCorrect} / ${args.numQuestions}"
        binding.scoreLabel.text = "correct answers"

        // Play Again → pop back to a fresh GameFragment
        binding.nextMatchButton.setOnClickListener {
            findNavController().navigate(R.id.action_gameWonFragment_to_gameFragment)
        }

        // ── Register the share menu using the modern MenuProvider API ──────────
        // (Replaces the deprecated setHasOptionsMenu / onCreateOptionsMenu in Fragment)
        requireActivity().addMenuProvider(object : MenuProvider {

            /**
             * Inflate winner_menu.xml and apply the TODO 04 visibility guard.
             *
             * TODO 04 ─────────────────────────────────────────────────────────
             * Call resolveActivity() on the share intent and pass the
             * package manager via requireActivity().packageManager (NOT activity!!).
             * If no app can handle ACTION_SEND → resolveActivity() returns null
             * → hide the share icon to prevent ActivityNotFoundException crash.
             */
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.winner_menu, menu)

                // TODO 04a: getShareIntent().resolveActivity(requireActivity().packageManager)
                // TODO 04b: setVisible(false)  ← hide when no app found
                @Suppress("DEPRECATION")
                if (null == getShareIntent().resolveActivity(requireActivity().packageManager)) {
                    menu.findItem(R.id.share)?.setVisible(false)
                }
            }

            /**
             * TODO 05 ─────────────────────────────────────────────────────────
             * Match the tapped item ID to R.id.share using a when expression,
             * then call shareSuccess() which internally calls startActivity().
             *
             *   when (item.itemId) {
             *       R.id.share -> shareSuccess()
             *   }
             */
            override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
                when (menuItem.itemId) {
                    R.id.share -> shareSuccess()
                }
                return true
            }

        }, viewLifecycleOwner)   // Scoped to fragment lifecycle — auto-removed on destroy
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  TODO 01 │ TODO 02 │ TODO 03  —  Build the share Intent
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Constructs the implicit share [Intent].
     *
     * TODO 01 — Intent(Intent.ACTION_SEND)
     *   Creates an implicit intent with the ACTION_SEND action.
     *   Android shows a chooser of every app that declares an intent-filter
     *   for ACTION_SEND + text/plain (Messages, Gmail, Twitter, Telegram …).
     *
     * TODO 02 — .setType("text/plain")
     *   MIME type tells Android which apps qualify as handlers.
     *   "text/plain" → any app that can send/share text.
     *
     * TODO 03 — .putExtra(Intent.EXTRA_TEXT, getString(R.string.share_success_text, …))
     *   Attaches the payload. Intent.EXTRA_TEXT is the standard key for
     *   sharing text; the receiving app reads it with getStringExtra(EXTRA_TEXT).
     */
    private fun getShareIntent(): Intent {
        val args = GameWonFragmentArgs.fromBundle(requireArguments())

        // TODO 01 — create the implicit intent
        val shareIntent = Intent(Intent.ACTION_SEND)

        // TODO 02 — set MIME type
        // TODO 03 — attach the text payload using EXTRA_TEXT
        shareIntent
            .setType("text/plain")
            .putExtra(
                Intent.EXTRA_TEXT,
                getString(
                    R.string.share_success_text,
                    args.numCorrect,
                    args.numQuestions
                )
            )

        return shareIntent
    }

    /**
     * Launches the Android share chooser.
     * Called by the MenuProvider when R.id.share is tapped (TODO 05).
     */
    private fun shareSuccess() {
        startActivity(getShareIntent())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
