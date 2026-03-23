package defpackage;

import android.view.View;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class wb {
    protected Object a;
    protected WeakReference b;
    protected View.OnAttachStateChangeListener c = new a();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            wb.this.f();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            wb.this.g();
            view.removeOnAttachStateChangeListener(this);
        }
    }

    protected abstract void a();

    public wb b(Object obj) {
        this.a = obj;
        return this;
    }

    public wb c(ImageView imageView) {
        this.b = new WeakReference(imageView);
        return this;
    }

    protected boolean d() {
        WeakReference weakReference = this.b;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    public wb e() {
        ((ImageView) this.b.get()).addOnAttachStateChangeListener(this.c);
        a();
        return this;
    }

    protected void h(String str, long j) {
        String valueOf = String.valueOf(j);
        int length = valueOf.length();
        if (length > 11) {
            valueOf = valueOf.substring(length - 11);
        }
        Thread.currentThread().setName(str + valueOf);
    }

    protected void f() {
    }

    protected void g() {
    }
}
