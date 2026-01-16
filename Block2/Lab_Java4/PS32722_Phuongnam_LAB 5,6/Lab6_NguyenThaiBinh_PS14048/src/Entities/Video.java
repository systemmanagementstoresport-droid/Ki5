package Entities;

import java.io.Serializable;
import javax.persistence.*;
import java.util.List;


@Entity
@Table(name="Videos")
@NamedQueries({
	@NamedQuery(name="Video.findAll", 
			query="SELECT v FROM Video v"),
	@NamedQuery(name="Video.findByUser",
			query="Select f.video from Favorite f where f.user.userID = :getUserID"),
	@NamedQuery(name="Video.findVideoByTitles",
			query="Select DISTINCT f.video from Favorite f where f.video.title like :getVideoTitle"),
	@NamedQuery(name="Video.favoriteVidsInRange",
			query="Select DISTINCT f.video from Favorite f where f.likeDate between :getMinDate and :getMaxDate"),
//	@NamedQuery(name="Video.findByMonths",
//			query="Select DISTINCT f.video from Favorite f where month(f.likeDate) in ( :months )")
})
@NamedNativeQueries({
	@NamedNativeQuery(name = "Report.random5", query = "Select top 5 * from Videos Order By newid()",resultClass = Video.class),
})

public class Video implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(unique=true, nullable=false, length=11)
	private String videoID;

	private boolean active;

	private String description;

	private String poster;

	private String title;

	private int views;

	@OneToMany(mappedBy="video")
	private List<Favorite> favorites;

	public Video() {
	}
	public String getVideoID() {
		return this.videoID;
	}

	public void setVideoID(String videoID) {
		this.videoID = videoID;
	}

	public boolean getActive() {
		return this.active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getPoster() {
		return this.poster;
	}

	public void setPoster(String poster) {
		this.poster = poster;
	}

	public String getTitle() {
		return this.title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getViews() {
		return this.views;
	}

	public void setViews(int views) {
		this.views = views;
	}

	public List<Favorite> getFavorites() {
		return this.favorites;
	}

	public void setFavorites(List<Favorite> favorites) {
		this.favorites = favorites;
	}

	public Favorite addFavorite(Favorite favorite) {
		getFavorites().add(favorite);
		favorite.setVideo(this);

		return favorite;
	}

	public Favorite removeFavorite(Favorite favorite) {
		getFavorites().remove(favorite);
		favorite.setVideo(null);

		return favorite;
	}

}