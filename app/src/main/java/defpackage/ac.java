package defpackage;

import android.view.View;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ac {
    protected Object a;
    protected WeakReference b;
    protected View.OnAttachStateChangeListener c = new a();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            ac.this.f();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ac.this.g();
            view.removeOnAttachStateChangeListener(this);
        }
    }

    protected abstract void a();

    public ac b(Object obj) {
        this.a = obj;
        return this;
    }

    public ac c(ImageView imageView) {
        this.b = new WeakReference(imageView);
        return this;
    }

    protected boolean d() {
        WeakReference weakReference = this.b;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    public ac e() {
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
