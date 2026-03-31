package net.metaquotes.channels;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import defpackage.kg;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class q {
    protected Context a;
    protected Activity b;
    protected View c;
    protected View d;

    public q(Context context, View view) {
        this.a = context;
        this.c = view;
        this.d = view.findViewById(c());
    }

    protected View b(int i) {
        return this.d.findViewById(i);
    }

    protected abstract int c();

    protected int d(int i) {
        return this.a.getResources().getDimensionPixelSize(i);
    }

    protected String e(int i) {
        return this.a.getResources().getString(i);
    }

    public View f() {
        return this.d;
    }

    public void g() {
        this.d.setVisibility(8);
    }

    protected void h(View view) {
        view.setVisibility(8);
    }

    protected void i(View... viewArr) {
        for (View view : viewArr) {
            h(view);
        }
    }

    protected boolean j() {
        return k(f());
    }

    protected boolean k(View view) {
        return view.getVisibility() == 0;
    }

    public q l(View.OnClickListener onClickListener) {
        this.d.setOnClickListener(onClickListener);
        return this;
    }

    protected void m(kg kgVar) {
        Activity activity = this.b;
        if (activity instanceof FragmentActivity) {
            kgVar.A2(((FragmentActivity) activity).b0(), kgVar.I2());
        }
    }

    public void n() {
        this.d.setVisibility(0);
    }

    protected void o(View view) {
        view.setVisibility(0);
    }

    public void p(View view, boolean z) {
        if (z) {
            o(view);
        } else {
            h(view);
        }
    }

    public void q(boolean z) {
        p(this.d, z);
    }

    protected void r(View... viewArr) {
        for (View view : viewArr) {
            o(view);
        }
    }

    public q(Activity activity, Context context, View view) {
        this.b = activity;
        this.a = context;
        this.c = view;
        this.d = view.findViewById(c());
    }
}
