package com.example.androidtrivia

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections

public class TitleFragmentDirections private constructor() {
  public companion object {
    public fun actionTitleFragmentToGameFragment(): NavDirections =
        ActionOnlyNavDirections(R.id.action_titleFragment_to_gameFragment)
  }
}
