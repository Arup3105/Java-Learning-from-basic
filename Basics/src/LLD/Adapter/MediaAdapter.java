package LLD.Adapter;

interface MediaPlayer{
   public void play(String fileType, String filename);
}

class OldAudioPlayer {
    public void playMp3(String filename) {
        System.out.println("Playing MP3: " + filename);
    }
}


public class MediaAdapter implements MediaPlayer{
    private OldAudioPlayer oldAudioPlayer;

    MediaAdapter(OldAudioPlayer oldAudioPlayer){
        this.oldAudioPlayer = oldAudioPlayer;
    }
    @Override
    public void play(String fileType, String filename){
        if(fileType.equals("mp3")){
            OldAudioPlayer o1= new OldAudioPlayer();
            o1.playMp3(filename);
        }else if(fileType.equals("mp4") || fileType.equals("vlc")){
            System.out.println("Playing " + fileType + ": " + filename);
        }else{
            System.out.println("format not supported");
        }
    }
}

class Main{
    public static void main(String[] args){
        OldAudioPlayer o1= new OldAudioPlayer();
        MediaAdapter p1= new MediaAdapter(o1);
        p1.play("mp3","ABC");
        p1.play("mp4", "xyz");
        p1.play("xyz2","ABC");
    }
}
