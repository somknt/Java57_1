abstract class Exhibit{ 
protected String title; 
protected String artist; 
public Exhibit(String title, String artist) { 
 this.title = title; 
 this.artist = artist; 
} 

public void displayInfo() {
	// TODO 自動生成されたメソッド・スタブ
	
}

public void showLabel() { 
System.out.println("作品ラベルを表示します"); 
} 
public  void room() {
	System.out.println("【彫刻】" + title + "/作者:" + artist);
}
} 

class Painting extends Exhibit { 
private String medium; 

public Painting(String title, String artist, String medium) { 
super(title, artist); 
this.medium = medium; 
} 

@Override 
public void displayInfo() { 
System.out.println("【絵画】" + title + " / 作者：" + artist + " / 技法：" + medium); 
} 
} 

class Sculpture extends Exhibit { 
private String material; 

public Sculpture(String title, String artist, String material) { 
super(title, artist); 
this.material = material; 
} 

@Override 
public void displayInfo() { 
System.out.println("【彫刻】" + title + " / 作者：" + artist + " / 材質：" + material); 
} 
} 

class VideoArt extends Exhibit { 
private int duration; 

public VideoArt(String title, String artist, int duration) { 
super(title, artist); 
this.duration = duration; 
} 

@Override 
public void displayInfo() { 
System.out.println("【映像作品】" + title + " / 作者：" + artist + " / 再生時間：" + duration + "分"); 
} 
} 

 public class MuseumTest { 
public static void main(String[] args) { 
Exhibit[] exhibits = { 
new Painting("ひまわり", "ゴッホ", "油彩"), 
new Sculpture("ダビデ像", "ミケランジェロ", "大理石"), 
new VideoArt("都市の呼吸", "田中玲奈", 12) 
}; 

for (Exhibit e : exhibits) { 
e.room();
e.showLabel(); 
e.displayInfo(); 
System.out.println(); 
} 
} 
}