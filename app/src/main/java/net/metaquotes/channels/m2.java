package net.metaquotes.channels;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import defpackage.ea2;
import defpackage.i80;
import defpackage.mb2;
import defpackage.z92;
import defpackage.za2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class m2 extends PopupWindow implements View.OnTouchListener, AdapterView.OnItemClickListener {
    private final ListView m;
    private a n;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
        void a(int i);
    }

    public m2(Context context) {
        super(context);
        ListView listView = (ListView) View.inflate(context, za2.J, null);
        this.m = listView;
        if (listView == null) {
            return;
        }
        setContentView(listView);
        setTouchInterceptor(this);
        setTouchable(true);
        setFocusable(true);
        setOutsideTouchable(true);
        setAnimationStyle(mb2.a);
        listView.setOnItemClickListener(this);
        setBackgroundDrawable(i80.e(context, ea2.T));
        setElevation(context.getResources().getDimensionPixelSize(z92.h));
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
        if (view == null) {
            return;
        }
        int[] iArr = {r3, 0};
        view.getLocationOnScreen(iArr);
        int width = iArr[0] - getWidth();
        super.showAtLocation(view, 51, width, iArr[1]);
        Context context = view.getContext();
        if (context != null) {
            ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 2);
        }
    }
}
