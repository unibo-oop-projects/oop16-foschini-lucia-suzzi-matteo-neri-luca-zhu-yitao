package src.pkgModel.pkgLevels;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.ImageIcon;

public class ImageLoader {
	List<Pipe> allTubes = new ArrayList<>();
	ImageIcon VE,VF,OE,OF;
	ImageIcon LE,RE,DE,UE,LF,UF,RF,DF;
	ImageIcon START,FINISH,EMPTY;
	ImageIcon DW_D1, DW_D2, DW_R1,DW_R2;
	ImageIcon LE_D1, LE_D2, LE_L1,LE_L2;
	ImageIcon RI_R1, RI_R2, RI_T1,RI_T2;
	ImageIcon UP_L1, UP_L2, UP_T1,UP_T2;
	ImageIcon HO_L1, HO_L2, HO_R1,HO_R2;
	ImageIcon VE_T1, VE_T2, VE_D1,VE_D2;
	Pipe t0,t1,t2,t3,t4,t5,t6;
	public static ImageLoader SINGLETON = new ImageLoader();
	
	public static ImageLoader getLoaderInstance(){
		return SINGLETON;
	}
	public void loadImages() {
		 try { 
			    LE = new ImageIcon("tubi/LEFT/LE.png");
			    LF = new ImageIcon("tubi/LEFT/LF.png");    
			    RE = new ImageIcon("tubi/RIGHT/RE.png");
			    RF = new ImageIcon("tubi/RIGHT/RF.png");
			    UE = new ImageIcon("tubi/UP/UE.png");
			    UF = new ImageIcon("tubi/UP/UF.png");
			    DE = new ImageIcon("tubi/DOWN/DE.png");
			    DF = new ImageIcon("tubi/DOWN/DF.png");
			    VE = new ImageIcon("tubi/VERTIC/VE.png");
			    VF = new ImageIcon("tubi/VERTIC/VF.png");
			    OE = new ImageIcon("tubi/HORIZ/OE.png");
			    OF = new ImageIcon("tubi/HORIZ/OF.png");
			    START	 = PlumberModelImpl.resizeIcon(new ImageIcon("tubi/Beginning.png"),67,64);
			    FINISH = PlumberModelImpl.resizeIcon(new ImageIcon("tubi/FINISH.png"),67,64);
			    EMPTY = PlumberModelImpl.resizeIcon(new ImageIcon("tubi/EMPTY.png"), 67, 64);
			    
			    DW_D1 = new ImageIcon("tubi/DOWN/DOWN/DW_D1.png");
			    DW_D2 = new ImageIcon("tubi/DOWN/DOWN/DW_D2.png");
			    
			    
			    DW_R1 = new ImageIcon("tubi/DOWN/RIGHT/DW_R1.png");
			    DW_R2 = new ImageIcon("tubi/DOWN/RIGHT/DW_R2.png");
			    
			    
			    RI_R1 = new ImageIcon("tubi/RIGHT/RIGHT/RI_R1.png");
			    RI_R2 = new ImageIcon("tubi/RIGHT/RIGHT/RI_R2.png");
			    
			    
			    RI_T1 = new ImageIcon("tubi/RIGHT/TOP/RI_T1.png");
			    RI_T2 = new ImageIcon("tubi/RIGHT/TOP/RI_T2.png");
			   
			    
			    LE_D1 = new ImageIcon("tubi/LEFT/DOWN/LE_D1.png");
			    LE_D2 = new ImageIcon("tubi/LEFT/DOWN/LE_D2.png");
			    
			    
			    LE_L1 = new ImageIcon("tubi/LEFT/LEFT/LE_L1.png");
			    LE_L2 = new ImageIcon("tubi/LEFT/LEFT/LE_L2.png");
			    
			    
			    UP_T1 = new ImageIcon("tubi/UP/TOP/UP_T1.png");
			    UP_T2 = new ImageIcon("tubi/UP/TOP/UP_T2.png");
			    
			    
			    UP_L1 = new ImageIcon("tubi/UP/LEFT/UP_L1.png");
			    UP_L2 = new ImageIcon("tubi/UP/LEFT/UP_L2.png");
			   
			    
			    HO_L1 = new ImageIcon("tubi/HORIZ/LEFT/HO_L1.png");
			    HO_L2 = new ImageIcon("tubi/HORIZ/LEFT/HO_L2.png");
			    
			    
			    HO_R1 = new ImageIcon("tubi/HORIZ/RIGHT/HO_R1.png");
			    HO_R2 = new ImageIcon("tubi/HORIZ/RIGHT/HO_R2.png");
			    
			    
			    VE_D1 = new ImageIcon("tubi/VERTIC/DOWN/VE_D1.png");
			    VE_D2 = new ImageIcon("tubi/VERTIC/DOWN/VE_D2.png");
			    
			    
			    VE_T1 = new ImageIcon("tubi/VERTIC/TOP/VE_T1.png");
			    VE_T2 = new ImageIcon("tubi/VERTIC/TOP/VE_T2.png");
			    
			    
			    
			   
			    
			     t1 = new Pipe(LE,LF, 0,"CL",2,-1, Arrays.asList(LE_L1,LE_L2,LF,LF),Arrays.asList(LE_D1,LE_D2,LF,LF));
			   
			     t2 = new Pipe(UE,UF, 1,"CU",1,2, Arrays.asList(UP_T1,UP_T2,UF,UF),Arrays.asList(UP_L1,UP_L2,UF,UF));
			     t3 = new Pipe(RE,RF, 2,"CR",-2,1,Arrays.asList(RI_T1,RI_T2,RF,RF), Arrays.asList(RI_R1,RI_R2,RF,RF));
			     
			     t4 = new Pipe(DE,DF, 3,"CD",-1,-2,Arrays.asList(DW_D1,DW_D2,DF,DF), Arrays.asList(DW_R1,DW_R2,DF,DF));
			     t5 = new Pipe(VE,VF, 0,"SV",1,-1,Arrays.asList(VE_T1,VE_T2,VF,VF),Arrays.asList(VE_D1,VE_D2,VF,VF));
			     t6 = new Pipe(OE,OF, 1,"SO",2,-2,Arrays.asList(HO_L1,HO_L2,OF,OF),Arrays.asList(HO_R1,HO_R2,OF,OF));
			    
			     t1.addTubes(t2);
			     t2.addTubes(t3);
			     t3.addTubes(t4);
			    
			    
			     
			  
			    allTubes.addAll(Arrays.asList(t1,t2,t3,t4));
			    
			  } catch (Exception ex) {
			    System.out.println(ex);
			  }

	}
	public Pipe getTube(String tubeType) {
		// TODO Auto-generated method stub
		Pipe tube=null;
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

}
