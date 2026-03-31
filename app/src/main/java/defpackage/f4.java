package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import defpackage.g1;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.Publisher;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.DemoResultRecord;
import net.metaquotes.metatrader4.types.ServerRecord;
import net.metaquotes.metatrader4.ui.MainActivity;
import net.metaquotes.metatrader4.ui.accounts.ServersListFragment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class f4 extends g01 implements g1.c {
    jg2 N0;
    private d K0 = d.IDLE;
    private DemoResultRecord L0 = null;
    private final d82 M0 = new d82() { // from class: d4
        @Override // defpackage.d82
        public final void a(int i, int i2, Object obj) {
            f4.this.M2(i, i2, obj);
        }
    };
    private final d82 O0 = new a();
    private final d82 P0 = new d82() { // from class: e4
        @Override // defpackage.d82
        public final void a(int i, int i2, Object obj) {
            f4.G2(i, i2, obj);
        }
    };
    protected final d82 Q0 = new b();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements d82 {
        a() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            f4.this.L2();
            g1 w = g1.w();
            if (f4.this.K0 == d.ALLOC) {
                f4.this.L0 = w.q();
            }
            if (f4.this.L0 == null) {
                if (i == 3) {
                    Settings.m("Registration.FirstRun", false);
                    if (f4.this.H() instanceof MainActivity) {
                        ServersListFragment.V2(f4.this.N0);
                    }
                    f4.this.n2();
                    return;
                }
                return;
            }
            f4.this.K0 = d.CONNECT;
            Publisher.subscribe(1, f4.this.Q0);
            if (w.r() != null) {
                net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
                if (r0 != null) {
                    r0.l(f4.this.L0.a, f4.this.L0.b, true);
                }
                f4.this.N0.d(R.id.content, R.id.nav_quotes, null);
                f4.this.n2();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements d82 {
        b() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            if (i < 2) {
                return;
            }
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if ((r0 == null || f4.this.L0 == null || r0.h() == f4.this.L0.a) && f4.this.K0 == d.CONNECT) {
                f4.this.n2();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class c extends Drawable {
        private final Paint a;
        private final float[] b;
        private final int[] c;
        private final RectF d;
        private SweepGradient e;

        public c() {
            Paint paint = new Paint();
            this.a = paint;
            this.b = new float[]{0.75f, 1.0f};
            this.c = new int[]{25855, -16751361};
            this.d = new RectF();
            paint.setAntiAlias(true);
        }

        private float a() {
            return (System.currentTimeMillis() % 1500) / 1499.0f;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.e == null) {
                return;
            }
            float a = a();
            Rect bounds = getBounds();
            RectF rectF = this.d;
            rectF.left = bounds.left;
            rectF.right = bounds.right;
            rectF.top = bounds.top;
            rectF.bottom = bounds.bottom;
            int width = bounds.width() / 2;
            int height = bounds.height() / 2;
            this.a.setShader(this.e);
            canvas.save();
            float f = width;
            float f2 = height;
            canvas.rotate(a * 360.0f, f, f2);
            canvas.drawArc(this.d, 0.0f, 360.0f, true, this.a);
            canvas.rotate(180.0f, f, f2);
            canvas.drawArc(this.d, 0.0f, 360.0f, true, this.a);
            int b = (int) ml1.b(2.0f);
            RectF rectF2 = this.d;
            float f3 = b;
            rectF2.left += f3;
            rectF2.right -= f3;
            rectF2.top += f3;
            rectF2.bottom -= f3;
            this.a.setColor(-1);
            this.a.setShader(null);
            canvas.restore();
            canvas.drawOval(this.d, this.a);
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return 1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return 1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.a.setAlpha(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setBounds(int i, int i2, int i3, int i4) {
            super.setBounds(i, i2, i3, i4);
            this.e = new SweepGradient((i3 - i) / 2, (i4 - i2) / 2, this.c, this.b);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.a.setColorFilter(colorFilter);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    enum d {
        IDLE,
        ALLOC,
        CONNECT
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M2(int i, int i2, Object obj) {
        t();
    }

    public static void N2(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return;
        }
        try {
            new f4().A2(fragmentActivity.b0(), null);
        } catch (IllegalStateException unused) {
        }
    }

    public void L2() {
        TextView textView;
        View s0 = s0();
        ServerRecord r = g1.w().r();
        String str = r == null ? "" : r.m;
        if (s0 == null || (textView = (TextView) s0.findViewById(R.id.main_title)) == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                textView.setText(R.string.open_demo_account_title);
            } else {
                textView.setText(i0().getString(R.string.opening_auto_account, str));
            }
        } catch (RuntimeException unused) {
            textView.setText((CharSequence) null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Dialog q2 = q2();
        if (q2 != null) {
            q2.requestWindowFeature(1);
        }
        return layoutInflater.inflate(R.layout.fragment_auto_account, viewGroup, false);
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        Publisher.subscribe(32758, this.O0);
        Publisher.subscribe(8102, this.P0);
        Publisher.subscribe(8103, this.M0);
        if (this.K0 == d.IDLE) {
            g1.w().P(this, H());
            this.K0 = d.ALLOC;
        } else if (g1.w().r() == null) {
            n2();
        }
        L2();
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        Publisher.unsubscribe(32758, this.O0);
        Publisher.unsubscribe(8102, this.P0);
        Publisher.unsubscribe(8103, this.M0);
        Publisher.unsubscribe(1, this.Q0);
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        View findViewById = view.findViewById(R.id.animation);
        if (findViewById != null) {
            findViewById.setBackgroundDrawable(new c());
        }
    }

    @Override // androidx.fragment.app.f, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (g1.w().Q() == g1.e.FAST_ALLOC) {
            g1.w().D();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // g1.c
    public void t() {
        Settings.m("Registration.FirstRun", false);
        n2();
        ServersListFragment.V2(this.N0);
    }

    @Override // g1.c
    public void c() {
    }

    public static /* synthetic */ void G2(int i, int i2, Object obj) {
    }
}
