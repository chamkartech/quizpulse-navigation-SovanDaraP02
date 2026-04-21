package com.example.android.androidtrivia

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections

public class GameFragmentDirections private constructor() {
  public companion object {
    public fun actionGameFragmentToGameWonFragment(): NavDirections =
        ActionOnlyNavDirections(R.id.action_gameFragment_to_gameWonFragment)

    public fun actionGameFragmentToGameOverFragment(): NavDirections =
        ActionOnlyNavDirections(R.id.action_gameFragment_to_gameOverFragment)
  }
}
