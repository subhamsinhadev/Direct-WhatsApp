package android.widget;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import subham.sinha.dev.DWa.R;
import android.text.TextWatcher;

public class AutoComplete extends AutoCompleteTextView implements TextWatcher {

	private Drawable icClear;
    
    
   public AutoComplete (Context c,AttributeSet as){
	   
	   
	   
	   
	   super(c,as);
	   init(c,as);
	   
	   
   }
    private void init(Context context, AttributeSet attributeSet) {
		String[] MnameList = {"Hi","Hello","How are you?","How are you doing?","Are you busy?","Remembered Me ?","Good Morning ","Good Night","Good Afternoon","Have a memorable day ","What are your leisure activities","Keep Growing ",
            "Good Evening ","Hello Baby ","I love you","I hate you","Fuck Off MotherFucker","How are you my friend? ","When Returning Back Home","Take Care","Kya Kar raha hai?","Bhul gaya ","Kaisa hai","Forgotten Me?","Kya kar raha hai?","Are you healthy?","Kahan hai tu?",
            "Kaisa hai mera beta","Yaad hoon main?","Good Bye ","Have a good time",""};
		
		
		ArrayAdapter multiadpter= new ArrayAdapter(getContext(), android.R.layout.simple_list_item_1, MnameList);
		setAdapter(multiadpter);

		// set threshold value 1 that helps to start the searching from first character
	  setThreshold(1);
		// set tokenizer that distinguish the various substrings by comma
//	setTokenizer(new MultiAutoCompleteTextView.CommaTokenizer());
		
		
		
		
		this.icClear = getResources().getDrawable(R.drawable.ic_clear);
        this.icClear.setTint(Color.WHITE);
        GradientDrawable gd= new GradientDrawable();
        gd.setColors(new int[]{Color.parseColor("#FF363A40"),Color.parseColor("#FF363A40")});
        gd.setCornerRadii(new float[]{50, 50, 10, 10, 50, 50, 10, 10});
        gd.setOrientation(GradientDrawable.Orientation.TR_BL);
        gd.setStroke(5,Color.parseColor("#FF20293D"));

		GradientDrawable dr= new GradientDrawable();
        dr.setColors(new int[]{Color.parseColor("#FF363A40"),Color.parseColor("#FF363A40")});
        dr.setCornerRadius(50);
        dr.setOrientation(GradientDrawable.Orientation.TR_BL);
        dr.setStroke(5,Color.parseColor("#FF20293D"));
		
		setBackgroundDrawable(gd);
		setDropDownBackgroundDrawable(dr);
		setDropDownVerticalOffset(28);
		setTextColor(Color.WHITE);
		setHintTextColor(Color.WHITE);
        addTextChangedListener(this);
    }

    public void afterTextChanged(Editable editable) {
        Drawable[] compoundDrawables = getCompoundDrawables();
        if (length() > 0) {
            setCompoundDrawablesWithIntrinsicBounds(compoundDrawables[0], compoundDrawables[1], this.icClear, compoundDrawables[3]);
        } else {
            setCompoundDrawablesWithIntrinsicBounds(compoundDrawables[0], compoundDrawables[1], (Drawable) null, compoundDrawables[3]);
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            if (x >= getWidth() - getCompoundPaddingRight() && x < getWidth()) {
                setText(new String());
            }
        }
        return super.onTouchEvent(motionEvent);
    }
   
   
}
