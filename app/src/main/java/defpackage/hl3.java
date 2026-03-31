package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class hl3 extends PopupWindow implements View.OnTouchListener, AdapterView.OnItemClickListener {
    private ListView m;
    private a n;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
        void a(int i);
    }

    public hl3(Context context) {
        super(context);
        ListView listView = (ListView) View.inflate(context, R.layout.popup_list, null);
        this.m = listView;
        if (listView == null) {
            return;
        }
        setContentView(listView);
        setTouchInterceptor(this);
        setTouchable(true);
        setFocusable(true);
        setOutsideTouchable(true);
        setAnimationStyle(R.style.Animations_PopDownMenu_Right);
        this.m.setOnItemClickListener(this);
        setBackgroundDrawable(i80.e(context, R.drawable.popup_menu_background));
        setElevation(context.getResources().getDimensionPixelSize(R.dimen.popup_menu_elevation));
        setHeight(-2);
        setWidth(-2);
    }

    public void a(ListAdapter listAdapter) {
        this.m.setAdapter(listAdapter);
    }

    public void b(a aVar) {
        this.n = aVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        a aVar = this.n;
        if (aVar != null) {
            aVar.a(i);
        }
        if (isShowing()) {
            dismiss();
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 4) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        InputMethodManager inputMethodManager;
        if (view == null) {
            return;
        }
        int[] iArr = {0, r3};
        view.getLocationOnScreen(iArr);
        int height = iArr[1] + view.getHeight();
        super.showAtLocation(view, 51, iArr[0], height);
        Context context = view.getContext();
        if (context == null || (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 2);
    }
}
