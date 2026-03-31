package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.HashMap;
import java.util.Map;
import net.metaquotes.channels.Publisher;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class fm1 {
    private final Map a = new HashMap();
    private final ld3 b;
    private final Context c;

    public fm1(Context context) {
        this.b = new ld3(context);
        this.c = context;
    }

    public void a(long j, cm1 cm1Var) {
        this.a.put(Long.valueOf(j), cm1Var);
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

    public synchronized cm1 e(long j) {
        return (cm1) this.a.get(Long.valueOf(j));
    }

    public BitmapDrawable f(String str) {
        return this.b.d(str);
    }

    public cm1 g(long j, Bitmap bitmap, int[] iArr, boolean z) {
        synchronized (this.a) {
            try {
                cm1 cm1Var = (cm1) this.a.get(Long.valueOf(j));
                if (cm1Var != null) {
                    cm1Var.b = bitmap;
                    cm1Var.f = z;
                    if (iArr != null && iArr.length >= 2) {
                        cm1Var.d = iArr[0];
                        cm1Var.e = iArr[1];
                    }
                    Publisher.publish(1020, 17, 0);
                    return cm1Var;
                }
                if (bitmap == null) {
                    return null;
                }
                cm1 cm1Var2 = new cm1();
                cm1Var2.a = j;
                cm1Var2.b = bitmap;
                cm1Var2.f = z;
                if (iArr != null && iArr.length >= 2) {
                    cm1Var2.d = iArr[0];
                    cm1Var2.e = iArr[1];
                }
                this.a.put(Long.valueOf(j), cm1Var2);
                Publisher.publish(1020, 17, 0);
                return cm1Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
