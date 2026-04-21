package com.example.trivia

import android.os.Bundle
import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import kotlin.Int

public class GameFragmentDirections private constructor() {
  private data class ActionGameFragmentToGameWonFragment(
    public val numQuestions: Int,
    public val numCorrect: Int,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_gameFragment_to_gameWonFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putInt("numQuestions", this.numQuestions)
        result.putInt("numCorrect", this.numCorrect)
        return result
      }
  }

  public companion object {
    public fun actionGameFragmentToGameWonFragment(numQuestions: Int, numCorrect: Int):
        NavDirections = ActionGameFragmentToGameWonFragment(numQuestions, numCorrect)

    public fun actionGameFragmentToGameOverFragment(): NavDirections =
        ActionOnlyNavDirections(R.id.action_gameFragment_to_gameOverFragment)
  }
}
