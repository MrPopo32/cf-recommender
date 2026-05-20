package rec.dataset;

public class Rating {
	private int userId;
	private int itemId;
	private double rating;

	public Rating(int userId, int itemId, double rating) {
		this.userId = userId;
		this.itemId = itemId;
		this.rating = rating;
	}

	/**
	 * @return the userId
	 */
	public int getUserId() {
		return userId;
	}

	/**
	 * @return the itemId
	 */
	public int getItemId() {
		return itemId;
	}

	/**
	 * @return the rating
	 */
	public double getRating() {
		return rating;
	}

	@Override
	public String toString() {
		return "(" + userId + ", " + itemId + ", " + rating + ")";
	}
}
