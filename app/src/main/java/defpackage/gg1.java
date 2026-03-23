package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.HashMap;
import java.util.Map;
import net.metaquotes.channels.Publisher;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class gg1 {
    private final Map a = new HashMap();
    private final qz2 b;
    private final Context c;

    public gg1(Context context) {
        this.b = new qz2(context);
        this.c = context;
    }

    public void a(long j, dg1 dg1Var) {
        this.a.put(Long.valueOf(j), dg1Var);
    }

    public void b(String str, Bitmap bitmap) {
        this.b.b(str, new BitmapDrawable(this.c.getResources(), bitmap));
    }

    public void c() {
        this.b.c();
    }

    public synchronized void d(long j) {
        this.a.remove(Long.valueOf(j));
    }

    public synchronized dg1 e(long j) {
        return (dg1) this.a.get(Long.valueOf(j));
    }

    public BitmapDrawable f(String str) {
        return this.b.d(str);
    }

    public dg1 g(long j, Bitmap bitmap, int[] iArr, boolean z) {
        synchronized (this.a) {
            try {
                dg1 dg1Var = (dg1) this.a.get(Long.valueOf(j));
                if (dg1Var != null) {
                    dg1Var.b = bitmap;
                    dg1Var.f = z;
                    if (iArr != null && iArr.length >= 2) {
                        dg1Var.d = iArr[0];
                        dg1Var.e = iArr[1];
                    }
                    Publisher.publish(1020, 17, 0);
                    return dg1Var;
                }
                if (bitmap == null) {
                    return null;
                }
                dg1 dg1Var2 = new dg1();
                dg1Var2.a = j;
                dg1Var2.b = bitmap;
                dg1Var2.f = z;
                if (iArr != null && iArr.length >= 2) {
                    dg1Var2.d = iArr[0];
                    dg1Var2.e = iArr[1];
                }
                this.a.put(Long.valueOf(j), dg1Var2);
                Publisher.publish(1020, 17, 0);
                return dg1Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
