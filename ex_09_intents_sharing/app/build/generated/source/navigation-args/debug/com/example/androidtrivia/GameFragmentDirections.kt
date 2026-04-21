package com.example.androidtrivia

import android.os.Bundle
import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import kotlin.Int

public class GameFragmentDirections private constructor() {
  private data class ActionGameFragmentToGameWonFragment(
    public val numCorrect: Int,
    public val numQuestions: Int,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_gameFragment_to_gameWonFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putInt("numCorrect", this.numCorrect)
        result.putInt("numQuestions", this.numQuestions)
        return result
      }
  }

  public companion object {
    public fun actionGameFragmentToGameWonFragment(numCorrect: Int, numQuestions: Int):
        NavDirections = ActionGameFragmentToGameWonFragment(numCorrect, numQuestions)

    public fun actionGameFragmentToGameOverFragment(): NavDirections =
        ActionOnlyNavDirections(R.id.action_gameFragment_to_gameOverFragment)
  }
}
