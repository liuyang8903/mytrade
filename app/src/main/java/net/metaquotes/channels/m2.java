package net.metaquotes.channels;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import defpackage.c22;
import defpackage.c70;
import defpackage.p02;
import defpackage.p12;
import defpackage.u02;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class m2 extends PopupWindow implements View.OnTouchListener, AdapterView.OnItemClickListener {
    private final ListView m;
    private a n;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        void a(int i);
    }

    public m2(Context context) {
        super(context);
        ListView listView = (ListView) View.inflate(context, p12.K, null);
        this.m = listView;
        if (listView == null) {
            return;
        }
        setContentView(listView);
        setTouchInterceptor(this);
        setTouchable(true);
        setFocusable(true);
        setOutsideTouchable(true);
        setAnimationStyle(c22.a);
        listView.setOnItemClickListener(this);
        setBackgroundDrawable(c70.e(context, u02.V));
        setElevation(context.getResources().getDimensionPixelSize(p02.h));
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
