package src.pkgModel.pkgLevels;

import java.awt.Image;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.ImageIcon;

public class ImageLoader {
	List<Pipe> allTubes; //= new ArrayList<>();
	ImageIcon VE,VF,OE,OF;
	ImageIcon LE,RE,DE,UE,LF,UF,RF,DF;
	ImageIcon START,FINISH,EMPTY;
	ImageIcon DW_D1, DW_D2, DW_R1,DW_R2;
	ImageIcon LE_D1, LE_D2, LE_L1,LE_L2;
	ImageIcon RI_R1, RI_R2, RI_T1,RI_T2;
	ImageIcon UP_L1, UP_L2, UP_T1,UP_T2;
	ImageIcon HO_L1, HO_L2, HO_R1,HO_R2;
	ImageIcon VE_T1, VE_T2, VE_D1,VE_D2;
	PipeImpl t0,t1,t2,t3,t4,t5,t6;
	public static final ImageLoader SINGLETON = new ImageLoader();
	
	public static ImageLoader getLoaderInstance(){
		return SINGLETON;
	}
	public void loadImages(final int x, final int y) {
		allTubes = new ArrayList<>();
		 try { 
			    LE = ImageLoader.resizeIcon(new ImageIcon("tubi/LEFT/LE.png"),x,y);
			    LF = ImageLoader.resizeIcon(new ImageIcon("tubi/LEFT/LF.png"),x,y);    
			    RE = ImageLoader.resizeIcon(new ImageIcon("tubi/RIGHT/RE.png"),x,y);
			    RF = ImageLoader.resizeIcon(new ImageIcon("tubi/RIGHT/RF.png"),x,y);
			    UE = ImageLoader.resizeIcon(new ImageIcon("tubi/UP/UE.png"),x,y);
			    UF = ImageLoader.resizeIcon(new ImageIcon("tubi/UP/UF.png"),x,y);
			    DE = ImageLoader.resizeIcon(new ImageIcon("tubi/DOWN/DE.png"),x,y);
			    DF = ImageLoader.resizeIcon(new ImageIcon("tubi/DOWN/DF.png"),x,y);
			    VE = ImageLoader.resizeIcon(new ImageIcon("tubi/VERTIC/VE.png"),x,y);
			    VF = ImageLoader.resizeIcon(new ImageIcon("tubi/VERTIC/VF.png"),x,y);
			    OE = ImageLoader.resizeIcon(new ImageIcon("tubi/HORIZ/OE.png"),x,y);
			    OF = ImageLoader.resizeIcon(new ImageIcon("tubi/HORIZ/OF.png"),x,y);
			    START	 = ImageLoader.resizeIcon(new ImageIcon("tubi/Beginning.png"),x,y);
			    FINISH = ImageLoader.resizeIcon(new ImageIcon("tubi/FINISH.png"),x,y);
			    EMPTY = ImageLoader.resizeIcon(new ImageIcon("tubi/EMPTY.png"), x, y);
			    
			    DW_D1 = ImageLoader.resizeIcon(new ImageIcon("tubi/DOWN/DOWN/DW_D1.png"),x,y);
			    DW_D2 = ImageLoader.resizeIcon(new ImageIcon("tubi/DOWN/DOWN/DW_D2.png"),x,y);
			    
			    
			    DW_R1 = ImageLoader.resizeIcon(new ImageIcon("tubi/DOWN/RIGHT/DW_R1.png"),x,y);
			    DW_R2 = ImageLoader.resizeIcon(new ImageIcon("tubi/DOWN/RIGHT/DW_R2.png"),x,y);
			    
			    
			    RI_R1 = ImageLoader.resizeIcon(new ImageIcon("tubi/RIGHT/RIGHT/RI_R1.png"),x,y);
			    RI_R2 = ImageLoader.resizeIcon(new ImageIcon("tubi/RIGHT/RIGHT/RI_R2.png"),x,y);
			    
			    
			    RI_T1 = ImageLoader.resizeIcon(new ImageIcon("tubi/RIGHT/TOP/RI_T1.png"),x,y);
			    RI_T2 = ImageLoader.resizeIcon(new ImageIcon("tubi/RIGHT/TOP/RI_T2.png"),x,y);
			   
			    
			    LE_D1 = ImageLoader.resizeIcon(new ImageIcon("tubi/LEFT/DOWN/LE_D1.png"),x,y);
			    LE_D2 = ImageLoader.resizeIcon(new ImageIcon("tubi/LEFT/DOWN/LE_D2.png"),x,y);
			    
			    
			    LE_L1 = ImageLoader.resizeIcon(new ImageIcon("tubi/LEFT/LEFT/LE_L1.png"),x,y);
			    LE_L2 = ImageLoader.resizeIcon(new ImageIcon("tubi/LEFT/LEFT/LE_L2.png"),x,y);
			    
			    
			    UP_T1 = ImageLoader.resizeIcon(new ImageIcon("tubi/UP/TOP/UP_T1.png"),x,y);
			    UP_T2 = ImageLoader.resizeIcon(new ImageIcon("tubi/UP/TOP/UP_T2.png"),x,y);
			    
			    
			    
			    UP_L1 = ImageLoader.resizeIcon(new ImageIcon("tubi/UP/LEFT/UP_L1.png"),x,y);
			    UP_L2 = ImageLoader.resizeIcon(new ImageIcon("tubi/UP/LEFT/UP_L2.png"),x,y);
			   
			    
			    HO_L1 = ImageLoader.resizeIcon(new ImageIcon("tubi/HORIZ/LEFT/HO_L1.png"),x,y);
			    HO_L2 = ImageLoader.resizeIcon(new ImageIcon("tubi/HORIZ/LEFT/HO_L2.png"),x,y);
			    
			    
			    HO_R1 = ImageLoader.resizeIcon(new ImageIcon("tubi/HORIZ/RIGHT/HO_R1.png"),x,y);
			    HO_R2 = ImageLoader.resizeIcon(new ImageIcon("tubi/HORIZ/RIGHT/HO_R2.png"),x,y);
			    
			    
			    VE_D1 = ImageLoader.resizeIcon(new ImageIcon("tubi/VERTIC/DOWN/VE_D1.png"),x,y);
			    VE_D2 = ImageLoader.resizeIcon(new ImageIcon("tubi/VERTIC/DOWN/VE_D2.png"),x,y);
			    
			    
			    VE_T1 = ImageLoader.resizeIcon(new ImageIcon("tubi/VERTIC/TOP/VE_T1.png"),x,y);
			    VE_T2 = ImageLoader.resizeIcon(new ImageIcon("tubi/VERTIC/TOP/VE_T2.png"),x,y);
			    
			    
			    
			   
			    
			     t1 = new PipeImpl(LE,LF, 0,"CL",2,-1, Arrays.asList(LE_L1,LE_L2,LF,LF),Arrays.asList(LE_D1,LE_D2,LF,LF));
			   
			     t2 = new PipeImpl(UE,UF, 1,"CU",1,2, Arrays.asList(UP_T1,UP_T2,UF,UF),Arrays.asList(UP_L1,UP_L2,UF,UF));
			     t3 = new PipeImpl(RE,RF, 2,"CR",-2,1,Arrays.asList(RI_T1,RI_T2,RF,RF), Arrays.asList(RI_R1,RI_R2,RF,RF));
			     
			     t4 = new PipeImpl(DE,DF, 3,"CD",-1,-2,Arrays.asList(DW_D1,DW_D2,DF,DF), Arrays.asList(DW_R1,DW_R2,DF,DF));
			     t5 = new PipeImpl(VE,VF, 0,"SV",1,-1,Arrays.asList(VE_T1,VE_T2,VF,VF),Arrays.asList(VE_D1,VE_D2,VF,VF));
			     t6 = new PipeImpl(OE,OF, 1,"SO",2,-2,Arrays.asList(HO_L1,HO_L2,OF,OF),Arrays.asList(HO_R1,HO_R2,OF,OF));
			    
			     t1.addPipes(t2);
			     t2.addPipes(t3);
			     t3.addPipes(t4);
			    
			    
			     
			  
			    allTubes.addAll(Arrays.asList(t1,t2,t3,t4));
			    
			  } catch (Exception ex) {
			    System.out.println(ex);
			  }

	}
	public PipeImpl getTube(String tubeType) {
		// TODO Auto-generated method stub
		PipeImpl tube=null;
		switch(tubeType){
			case "CL":{
				tube = t1;
				break;
			}
			case "CU":{
				tube = t2;
				break;
			}
			case "CR":{
				tube = t3;
				break;
			}
			case "CD":{
				tube = t4;
				break;
			}
			case "SV":{
				tube = t5;
				break;
			}
			case "SO":{
				tube = t6;
				break;
			}
		}
		return tube;
	}
	static ImageIcon resizeIcon(ImageIcon icon, int resizedWidth, int resizedHeight) {
	    Image img = icon.getImage();  
	    Image resizedImage = img.getScaledInstance(resizedWidth, resizedHeight,  java.awt.Image.SCALE_SMOOTH);  
	    return new ImageIcon(resizedImage);
	}
	public void resizeAllImages(int x, int y){
		/*t1.resetNextPipe();
		t2.resetNextPipe();
		t3.resetNextPipe();
		t4.resetNextPipe();*/
		this.loadImages(x, y);
	}

}
