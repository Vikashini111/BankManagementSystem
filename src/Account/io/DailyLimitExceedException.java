package Account.io;

public class DailyLimitExceedException  extends Exception{
		public DailyLimitExceedException(String message) {
			super(message);
		}
}
