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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class f53 extends PopupWindow implements View.OnTouchListener, AdapterView.OnItemClickListener {
    private ListView m;
    private a n;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        void a(int i);
    }

    public f53(Context context) {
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
        setAnimationStyle(2132017171);
        this.m.setOnItemClickListener(this);
        setBackgroundDrawable(c70.e(context, R.drawable.popup_menu_background));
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
