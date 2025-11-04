package beans;

import java.util.Random;

public class NumberGuessBean {
	private int answer;
	private boolean success;
	private String hint;
	private int numGuesses;
	
	public NumberGuessBean() {
		reset();
	}
	
	public void guess(String guess) {
		numGuesses++;
		int g;
		try {
			g = Integer.parseInt(guess);
		}catch (NumberFormatException e) {
			g= -1;
		}
		if(g==answer) {
			success = true;
		}else if(g==-1) {
			hint = "a number next time";
		}else if(g> answer) {
			hint = "lower";
		}
	}
	
	
	public int getAnswer() {
		return answer;
	}

	public boolean getSuccess() {
		return success;
	}

	public String getHint() {
		return hint;
	}

	public int getNumGuesses() {
		return numGuesses;
	}

	public void reset() {
		// TODO Auto-generated method stub
		this.answer = Math.abs(new Random().nextInt()%100)+1;
		this.success = false;
		this.numGuesses = 0;
	}
}
