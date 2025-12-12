package subham.sinha.dev.DWa;
 
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.ClipboardManager;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import subham.sinha.dev.DWa.R;

public class MainActivity extends Activity { 
RadioButton wa,wab;

     Button send,tst,share;
     EditText number,message,ccode;
	TextView auth; 
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MaterialTheme();
			
	//SendDialog();
        setContentView(R.layout.activity_main);
		if (getApplicationContext().getSharedPreferences("", 0).getBoolean("", true)) {
			boolean commit = getApplicationContext().getSharedPreferences("", 0).edit().putBoolean("", false).commit();

        
		
		
		ShowDA();
		}
	getActionBar().setSubtitle("Send Message To Unsaved Number");
						
        auth=findViewById(R.id.authour);
	number=findViewById(R.id.nu);
	share=findViewById(R.id.share);
		send=findViewById(R.id.send);
        message=findViewById(R.id.message);
        tst=findViewById(R.id.tst);
		
        ccode=findViewById(R.id.countrycode);
        GradientDrawable gd= new GradientDrawable();
        gd.setColors(new int[]{Color.parseColor("#FFF39A64"),Color.parseColor("#FF6560D8")});
        gd.setCornerRadius(50);
        gd.setOrientation(GradientDrawable.Orientation.TR_BL);
        gd.setStroke(5,Color.parseColor("#FF20293D"));
		
		
		GradientDrawable sh= new GradientDrawable();
        sh.setColors(new int[]{Color.parseColor("#FF363A40"),Color.parseColor("#FF363A40")});
        sh.setCornerRadius(50);
        sh.setOrientation(GradientDrawable.Orientation.TR_BL);
        sh.setStroke(5,Color.parseColor("#FF20293D"));
		
		
        tst.setVisibility(View.GONE);
anim(tst);

        GradientDrawable d= new GradientDrawable();
        d.setColors(new int[]{Color.parseColor("#FFA8FFB0"),Color.parseColor("#FF1DFFF2")});
        d.setCornerRadii(new float[]{50, 50, 10, 10, 50, 50, 10, 10});
        d.setOrientation(GradientDrawable.Orientation.TR_BL);
        d.setStroke(5,Color.parseColor("#FF20293D"));
        tst.setBackgroundDrawable(d);
        send.setBackgroundDrawable(gd);
		share.setBackgroundDrawable(sh);
		
		
	
		if(auth.getText().equals("Released By Subham :)")){

			Toast.makeText(getApplication(), "Validated:)", Toast.LENGTH_SHORT).show();

		}  else{

			AlertDialog dialog = new AlertDialog.Builder(MainActivity.this)
				.setTitle("Tampering Detected!! Bye")
				.setCancelable(false)
				.setMessage("This is unacceptable. The app is now going to exit.")
				.setPositiveButton("Exit", new DialogInterface.OnClickListener() {

					@Override
					public void onClick(DialogInterface dia, int which) {


						Intent homeIntent = new Intent(Intent.ACTION_MAIN);
						homeIntent.addCategory(Intent.CATEGORY_HOME);
						homeIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
						startActivity(homeIntent);
                        System.exit(0);
                        int s =4/0;
					}                
				})
                
                
            .setNeutralButton
            ("Download Official Version", new DialogInterface.OnClickListener() {

                    @Override
                    public void onClick(DialogInterface dia, int which) {


                        parseUrl("https://github.com/subhamsinhadev");
                        System.exit(0);
                    }                
				})
				.create();
			dialog.show();

		}
		
		
		
		share.setOnClickListener(new View.OnClickListener() {

				@Override
				public void onClick(View view) {
					if(ccode.getText().toString().isEmpty()&&number.getText().toString().isEmpty()){

						toasty(getApplicationContext(),"Text Field Are Empty :)");
						//	tst.setVisibility(View.VISIBLE);
						tst.setText("Enter Something Dude:)");

					}    else{


						tst.setVisibility(View.GONE);



						
						try {
							String url = "https://api.whatsapp.com/send?phone=" + "+" + ccode.getText().toString() + number.getText().toString() + "&text=" + URLEncoder.encode(message.getText().toString(), "UTF-8");
						
							ClipboardManager cm=(ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
							cm.setText(url);
							toasty(getApplicationContext(),"Copied:)");
							shareText("Hii",cm.getText().toString());			
							} catch (UnsupportedEncodingException e) {}


				}}
			});
		
        tst.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View view) {
                    tst.setVisibility(View.GONE);

                }
            });
        send.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View view) {
					
		
					if(isAppInstalled("com.whatsapp")) {
						if(ccode.getText().toString().isEmpty()&&number.getText().toString().isEmpty()){

							toasty(getApplicationContext(),"Enter Something Dude:)");
							//	tst.setVisibility(View.VISIBLE);
							tst.setText("Enter Something Dude:)");

						}    else{
							
							
                            try {
		String url = "https://api.whatsapp.com/send?phone="+"+" +ccode.getText().toString()+ number.getText().toString() + "&text=" + URLEncoder.encode(message.getText().toString(), "UTF-8");

		Intent i=new Intent();
		i.setAction(Intent.ACTION_VIEW);
		i.setData(Uri.parse(url));
	
		startActivity(i);
	} catch (UnsupportedEncodingException e) {}
	
	
	



	
}
						
						
						
						         
					} else {
						toasty(getApplicationContext(),"WhatsApp is not currently installed ");
					}
					
			
            }
            });
    }
	
    public void MaterialTheme(){
        int mat=Color.BLACK;
        GradientDrawable x=new GradientDrawable();
        x.setColor(mat);
       

		//FF202124
        getWindow().setStatusBarColor(mat);
        getWindow().setNavigationBarColor(Color.parseColor("#FF202124"));
        getActionBar().setBackgroundDrawable(x);
        //     





    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu,menu);
        
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()){
            
            
            
            case R.id.exit:
                finish();
                break;
				case R.id.help:
				GradientDrawable gd= new GradientDrawable();
				gd.setColors(new int[]{Color.parseColor("#FF363A40"),Color.parseColor("#FF363A40")});
				gd.setCornerRadius(50);
				gd.setOrientation(GradientDrawable.Orientation.TR_BL);
				gd.setStroke(5,Color.parseColor("#FF20293D"));
					
	String helpt=			"1. Open a chat window "+"\n"+
					"2. Input a contact number and message "+"\n"+
				"3. Open chat or share WhatsApp link";
				AlertDialog dialog = new AlertDialog.Builder(this)
                    .setTitle("Help!")
                    .setMessage(helpt)
                    .setPositiveButton("Ok", new DialogInterface.OnClickListener() {

						@Override
						public void onClick(DialogInterface dia, int which) {

						}
                    })
                              .create();
				dialog.show();	
				
				dialog.getWindow().setBackgroundDrawable(gd);
					
					break;
					
			case R.id.Email:
				Intent intent = new Intent(Intent.ACTION_SENDTO); // it's not ACTION_SEND
				intent.putExtra(Intent.EXTRA_SUBJECT, "Subject of email");
				intent.putExtra(Intent.EXTRA_TEXT, "Body of email");
				intent.setData(Uri.parse("mailto:subhamsinha9206@gmail.com")); // or just "mailto:" for blank
				intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK); // this will make such that when user returns to your app, your app is displayed, instead of the email app.
				startActivity(intent);
				break;
				
				case R.id.about:
				ShowDA();	
					break;
                default:
            
            
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onPictureInPictureRequested() {
        return super.onPictureInPictureRequested();
    }

    public void anim(View v){
        final float growTo = 1.2f;
        final long duration = 1200;

        ScaleAnimation grow = new ScaleAnimation(1, growTo, 1, growTo, 
                                                 Animation.RELATIVE_TO_SELF, 0.5f,
                                                 Animation.RELATIVE_TO_SELF, 0.5f);
        grow.setDuration(duration / 2);
    //    grow.setRepeatMode(1000);
       grow.setRepeatCount(1);
        ScaleAnimation shrink = new ScaleAnimation(growTo, 1, growTo, 1,
                                                   Animation.RELATIVE_TO_SELF, 0.5f,
                                                   Animation.RELATIVE_TO_SELF, 0.5f);
        shrink.setDuration(duration / 2);
        shrink.setStartOffset(duration / 2);
       // shrink.setRepeatMode(1000);
        shrink.setRepeatCount(1);
        AnimationSet growAndShrink = new AnimationSet(true);
        growAndShrink.setInterpolator(new LinearInterpolator());
        growAndShrink.addAnimation(grow);
        growAndShrink.addAnimation(shrink);
        v.startAnimation(growAndShrink);
        
        
   }
    
   
   
   public static void toasty(Context c,CharSequence s){
	   
	   GradientDrawable d= new GradientDrawable();
	   d.setColors(new int[]{Color.parseColor("#FFA8FFB0"),Color.parseColor("#FF1DFFF2")});
	   d.setCornerRadii(new float[]{50, 50, 10, 10, 50, 50, 10, 10});
	   d.setOrientation(GradientDrawable.Orientation.TR_BL);
	   d.setStroke(5,Color.parseColor("#FF20293D"));
	   Toast toast = Toast.makeText(c, s, Toast.LENGTH_LONG);
	   View toastView = toast.getView(); // This'll return the default View of the Toast.

	   /* And now you can get the TextView of the default View of the Toast. */
	   TextView toastMessage = (TextView) toastView.findViewById(android.R.id.message);

	   toastMessage.setTextColor(Color.BLACK);
	   toastMessage.setCompoundDrawablesWithIntrinsicBounds(R.drawable.subham_toast, 0, 0, 0);
	   toastMessage.setGravity(Gravity.CENTER);
	   toastMessage.setTypeface(null,Typeface.BOLD);
	   toastMessage.setCompoundDrawablePadding(16);
	   toastView.setBackgroundDrawable(d);
	   toast.show();
	   toast.setDuration(Toast.LENGTH_SHORT);
	   toast.setGravity(Gravity.BOTTOM,0,0);
	   
	   
   }
	public  void shareText(String subject,String body) {
		Intent txtIntent = new Intent(android.content.Intent.ACTION_SEND);
		txtIntent .setType("text/plain");
		txtIntent .putExtra(android.content.Intent.EXTRA_SUBJECT, subject);
		txtIntent .putExtra(android.content.Intent.EXTRA_TEXT, body);
		startActivity(Intent.createChooser(txtIntent ,"Share"));
	}
	
	public void ShowDA(){
		
		GradientDrawable gd= new GradientDrawable();
		gd.setColors(new int[]{Color.parseColor("#FF363A40"),Color.parseColor("#FF363A40")});
		gd.setCornerRadius(50);
		gd.setOrientation(GradientDrawable.Orientation.TR_BL);
		gd.setStroke(5,Color.parseColor("#FF20293D"));

		String helpt=			"This app is an fun project."+"It's only use is to Send Message To Unsaved Number."+"\n"+ "\n"+  "About Privacy:"+"\n"+
			"This app won't collect any data from your device."+"\n"+"\n"+
			"Permission:"+"\n"+
			"No Permission Are Requested  :)"+"\n"+ "\n"+"Version:"+"\n"+
			"Version 2.0 Released By Subham Sinha"+"\n"+"For Reporting Bugs and exclusive updates join our community :)"+"\n\n"+" I think i have given enough lecture just go and explore";//+"\n\n\n\t\t"+"Swipe Down To Dismiss";
		AlertDialog dialog = new AlertDialog.Builder(this)
			.setTitle("About!")
			.setMessage(helpt)
			.setPositiveButton("Github", new DialogInterface.OnClickListener() {

				@Override
				public void onClick(DialogInterface dia, int which) {
					parseUrl("https://github.com/subhamsinhadev");

				}
			})
			.setNeutralButton("Dismiss", new DialogInterface.OnClickListener() {

				@Override
				public void onClick(DialogInterface dia, int which) {

				}
			})
			
			.create();
		dialog.show();	
		LinearLayout ll=new LinearLayout(this);
dialog.setView(ll);
		dialog.getWindow().setBackgroundDrawable(gd);
		

		ll.setOnTouchListener(new OnSwipeTouchListener(MainActivity.this) {
				public void onSwipeTop() {
					Toast.makeText(MainActivity.this, "top", Toast.LENGTH_SHORT).show();
				}
				public void onSwipeRight() {
					Toast.makeText(MainActivity.this, "right", Toast.LENGTH_SHORT).show();
				}
				public void onSwipeLeft() {
					Toast.makeText(MainActivity.this, "left", Toast.LENGTH_SHORT).show();
				}
				public void onSwipeBottom() {
					Toast.makeText(MainActivity.this, "bottom", Toast.LENGTH_SHORT).show();
				}

			});
		
		
	}
	public void About_D(){
		
		String helpt=			"1. Open a chat window "+"\n"+
			"2. Input a contact number and message "+"\n"+
			"3. Open chat or share WhatsApp link";
		LayoutParams paras = new LayoutParams(
			LayoutParams.MATCH_PARENT,      
			LayoutParams.WRAP_CONTENT
		);
		paras.setMargins(dpToPx(this,10), 0, dpToPx(this,10), dpToPx(this,10));
		GradientDrawable btn =new GradientDrawable();
		btn.setColors(new int[]{Color.parseColor("#8b0ab7"),Color.parseColor("#0b85d0")});
		btn.setCornerRadius(25);
		//btn.setCornerRadius(25);
		btn.setOrientation(GradientDrawable.Orientation.TL_BR);
		final TextView msgView = new TextView(this);
		msgView.setTextColor(Color.parseColor("#FF00A884"));
		msgView.setText(helpt);
		//msgView.setGravity(Gravity.CENTER);
		msgView.setPadding(20, 20, 20, 20);
		msgView.setTextSize(20F);
		// msgView.setTypeface(Typeface.DEFAULT_BOLD);
		msgView.setTextColor(Color.WHITE);
		
		
		Button telegram = new Button(this);
		telegram.setTextColor(Color.WHITE);
		telegram.setText("Telegram");
		telegram.setGravity(Gravity.CENTER);
		telegram.setPadding(20, 20, 20, 20);
		telegram.setTextSize(16F);
		telegram.setTypeface(Typeface.DEFAULT_BOLD);
		//telegram.setTextColor(Color.WHITE);
		telegram.setBackgroundDrawable(btn);
		telegram.setLayoutParams(paras);
		final LinearLayout layout=new LinearLayout(this);
		layout.setOrientation(LinearLayout.VERTICAL);
		// layout.addView(gif);
		
		// layout.addView(img);
		layout.addView(msgView);
		layout.addView(telegram);
		AlertDialog dialog = new AlertDialog.Builder(this)
			.setTitle("Titie")
			.setMessage("Message")
			.setPositiveButton("Ok", new DialogInterface.OnClickListener() {

				@Override
				public void onClick(DialogInterface dia, int which) {

				}
			})
			.setNegativeButton("Cancel", null)
			.create();
		dialog.show();   

		setupcolours(dialog);
		dialog.setContentView(layout);
		
	}
	public static int dpToPx(Context context,float dp) {
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, dp, context.getResources().getDisplayMetrics());
    }
	private static void setupcolours (AlertDialog dialog){

        GradientDrawable gd= new GradientDrawable();
        //gd.setColor(Color.parseColor("#FF2D3538"));
        gd.setCornerRadius(20);
        //gd.setCornerRadius(20);
        gd.setOrientation(GradientDrawable.Orientation.TL_BR);
        gd.setColor(Color.parseColor("#FF0E0F34"));
        dialog.getWindow().getDecorView().setBackgroundColor(Color.TRANSPARENT);
        dialog.getWindow().setBackgroundDrawable(gd);
    }
	
	private boolean isAppInstalled(String packageName) {
        try {
            getPackageManager().getPackageInfo(packageName, PackageManager.GET_ACTIVITIES);
            return true;
        }
        catch (PackageManager.NameNotFoundException ignored) {
            return false;
        }
    }
	public void SendDialog()

    {LayoutParams paras = new LayoutParams(
			LayoutParams.MATCH_PARENT,      
			LayoutParams.WRAP_CONTENT
		);
		paras.setMargins(dpToPx(this,10), 0, dpToPx(this,10), dpToPx(this,10));
		
		GradientDrawable btn =new GradientDrawable();
		btn.setColors(new int[]{Color.parseColor("#8b0ab7"),Color.parseColor("#0b85d0")});
		btn.setCornerRadius(25);
		
		final Button msgView = new Button(this);
		msgView.setTextColor(Color.parseColor("#FF00A884"));
		msgView.setText("WhatsApp");
		//msgView.setGravity(Gravity.CENTER);
		msgView.setPadding(20, 20, 20, 20);
		msgView.setTextSize(20F);
		msgView.setLayoutParams(paras);
		// msgView.setTypeface(Typeface.DEFAULT_BOLD);
		msgView.setTextColor(Color.WHITE);


		Button telegram = new Button(this);
		telegram.setTextColor(Color.WHITE);
		telegram.setText("WhatsApp Bussiness");
		telegram.setGravity(Gravity.CENTER);
		telegram.setPadding(20, 20, 20, 20);
		telegram.setTextSize(16F);
	//	telegram.setTypeface(Typeface.DEFAULT_BOLD);
		//telegram.setTextColor(Color.WHITE);
	//	telegram.setBackgroundDrawable(btn);
		telegram.setLayoutParams(paras);
		final LinearLayout layout=new LinearLayout(this);
		layout.setOrientation(LinearLayout.VERTICAL);
		// layout.addView(gif);

		// layout.addView(img);
		layout.addView(msgView);
		layout.addView(telegram);
		
		
        AlertDialog dialog = new AlertDialog.Builder(this)
            .setTitle("Titie")
            .setMessage("Message")
            .setPositiveButton("Ok", new DialogInterface.OnClickListener() {

                @Override
                public void onClick(DialogInterface dia, int which) {

                }
            })
            .setNegativeButton("Cancel", null)
            .create();
        dialog.show();
		dialog.setContentView(layout);
setupcolours(dialog);

    }
	
	
	public void parseUrl(String url){
		
		
		
		Intent i = new Intent(Intent.ACTION_VIEW);
		i.setData(Uri.parse(url)); 
		startActivity(i);
	}
} 
/*
Released_By_SubhamSinha
 https://t.me/Masked_Modder
 
*/
