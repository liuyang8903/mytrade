package defpackage;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.SystemClock;
import android.text.format.DateUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class t8 extends cd1 {
    private Executor i;
    private volatile a j;
    private volatile a k;
    private long l;
    private long m;
    private Handler n;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    final class a extends im1 implements Runnable {
        boolean r;

        a() {
        }

        @Override // defpackage.im1
        protected Object b() {
            return t8.this.E();
        }

        @Override // defpackage.im1
        protected void g(Object obj) {
            t8.this.y(this, obj);
        }

        @Override // defpackage.im1
        protected void h(Object obj) {
            t8.this.z(this, obj);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.r = false;
            t8.this.A();
        }
    }

    public t8(Context context) {
        super(context);
        this.m = -10000L;
    }

    void A() {
        if (this.k != null || this.j == null) {
            return;
        }
        if (this.j.r) {
            this.j.r = false;
            this.n.removeCallbacks(this.j);
        }
        if (this.l > 0 && SystemClock.uptimeMillis() < this.m + this.l) {
            this.j.r = true;
            this.n.postAtTime(this.j, this.m + this.l);
        } else {
            if (this.i == null) {
                this.i = B();
            }
            this.j.c(this.i);
        }
    }

    protected Executor B() {
        return AsyncTask.THREAD_POOL_EXECUTOR;
    }

    public abstract Object C();

    protected Object E() {
        return C();
    }

    @Override // defpackage.cd1
    public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        super.g(str, fileDescriptor, printWriter, strArr);
        if (this.j != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.j);
            printWriter.print(" waiting=");
            printWriter.println(this.j.r);
        }
        if (this.k != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.k);
            printWriter.print(" waiting=");
            printWriter.println(this.k.r);
        }
        if (this.l != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            printWriter.print(DateUtils.formatElapsedTime(timeUnit.toSeconds(this.l)));
            printWriter.print(" mLastLoadCompleteTime=");
            if (this.m == -10000) {
                str2 = "--";
            } else {
                str2 = "-" + DateUtils.formatElapsedTime(timeUnit.toSeconds(SystemClock.uptimeMillis() - this.m));
            }
            printWriter.print(str2);
            printWriter.println();
        }
    }

    @Override // defpackage.cd1
    protected boolean l() {
        if (this.j == null) {
            return false;
        }
        if (!j()) {
            m();
        }
        if (this.k != null) {
            if (this.j.r) {
                this.j.r = false;
                this.n.removeCallbacks(this.j);
            }
            this.j = null;
            return false;
        }
        if (this.j.r) {
            this.j.r = false;
            this.n.removeCallbacks(this.j);
            this.j = null;
            return false;
        }
        boolean a2 = this.j.a(false);
        if (a2) {
            this.k = this.j;
            x();
        }
        this.j = null;
        return a2;
    }

    @Override // defpackage.cd1
    protected void n() {
        super.n();
        b();
        this.j = new a();
        A();
    }

    void y(a aVar, Object obj) {
        D(obj);
        if (this.k == aVar) {
            t();
            this.m = SystemClock.uptimeMillis();
            this.k = null;
            e();
            A();
        }
    }

    void z(a aVar, Object obj) {
        if (this.j != aVar) {
            y(aVar, obj);
            return;
        }
        if (i()) {
            D(obj);
            return;
        }
        c();
        this.m = SystemClock.uptimeMillis();
        this.j = null;
        f(obj);
    }

    public void x() {
    }

    public void D(Object obj) {
    }
}
