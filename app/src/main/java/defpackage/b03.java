package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class b03 {
    private float c;
    private float d;
    private wz2 g;
    private final TextPaint a = new TextPaint(1);
    private final yz2 b = new a();
    private boolean e = true;
    private WeakReference f = new WeakReference(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends yz2 {
        a() {
        }

        @Override // defpackage.yz2
        public void a(int i) {
            b03.this.e = true;
            b bVar = (b) b03.this.f.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // defpackage.yz2
        public void b(Typeface typeface, boolean z) {
            if (z) {
                return;
            }
            b03.this.e = true;
            b bVar = (b) b03.this.f.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public b03(b bVar) {
        j(bVar);
    }

    private float c(String str) {
        if (str == null) {
            return 0.0f;
        }
        return Math.abs(this.a.getFontMetrics().ascent);
    }

    private float d(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.a.measureText(charSequence, 0, charSequence.length());
    }

    private void i(String str) {
        this.c = d(str);
        this.d = c(str);
        this.e = false;
    }

    public wz2 e() {
        return this.g;
    }

    public float f(String str) {
        if (!this.e) {
            return this.d;
        }
        i(str);
        return this.d;
    }

    public TextPaint g() {
        return this.a;
    }

    public float h(String str) {
        if (!this.e) {
            return this.c;
        }
        i(str);
        return this.c;
    }

    public void j(b bVar) {
        this.f = new WeakReference(bVar);
    }

    public void k(wz2 wz2Var, Context context) {
        if (this.g != wz2Var) {
            this.g = wz2Var;
            if (wz2Var != null) {
                wz2Var.q(context, this.a, this.b);
                b bVar = (b) this.f.get();
                if (bVar != null) {
                    this.a.drawableState = bVar.getState();
                }
                wz2Var.p(context, this.a, this.b);
                this.e = true;
            }
            b bVar2 = (b) this.f.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void l(boolean z) {
        this.e = z;
    }

    public void m(boolean z) {
        this.e = z;
    }

    public void n(Context context) {
        this.g.p(context, this.a, this.b);
    }
}
