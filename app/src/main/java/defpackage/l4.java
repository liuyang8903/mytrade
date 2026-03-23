package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import defpackage.n1;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.Publisher;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.DemoResultRecord;
import net.metaquotes.metatrader4.types.ServerRecord;
import net.metaquotes.metatrader4.ui.MainActivity;
import net.metaquotes.metatrader4.ui.accounts.ServersListFragment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class l4 extends tv0 implements n1.c {
    e62 N0;
    private d K0 = d.IDLE;
    private DemoResultRecord L0 = null;
    private final sy1 M0 = new sy1() { // from class: j4
        @Override // defpackage.sy1
        public final void a(int i, int i2, Object obj) {
            l4.this.N2(i, i2, obj);
        }
    };
    private final sy1 O0 = new a();
    private final sy1 P0 = new sy1() { // from class: k4
        @Override // defpackage.sy1
        public final void a(int i, int i2, Object obj) {
            l4.H2(i, i2, obj);
        }
    };
    protected final sy1 Q0 = new b();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements sy1 {
        a() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            l4.this.M2();
            n1 w = n1.w();
            if (l4.this.K0 == d.ALLOC) {
                l4.this.L0 = w.q();
            }
            if (l4.this.L0 == null) {
                if (i == 3) {
                    Settings.m("Registration.FirstRun", false);
                    if (l4.this.H() instanceof MainActivity) {
                        ServersListFragment.U2(l4.this.N0);
                    }
                    l4.this.n2();
                    return;
                }
                return;
            }
            l4.this.K0 = d.CONNECT;
            Publisher.subscribe(1, l4.this.Q0);
            if (w.r() != null) {
                net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
                if (r0 != null) {
                    r0.l(l4.this.L0.a, l4.this.L0.b, true);
                }
                l4.this.N0.d(R.id.content, R.id.nav_quotes, null);
                l4.this.n2();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements sy1 {
        b() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            if (i < 2) {
                return;
            }
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if ((r0 == null || l4.this.L0 == null || r0.h() == l4.this.L0.a) && l4.this.K0 == d.CONNECT) {
                l4.this.n2();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
            int b = (int) of1.b(2.0f);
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    enum d {
        IDLE,
        ALLOC,
        CONNECT
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N2(int i, int i2, Object obj) {
        t();
    }

    public static void O2(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return;
        }
        try {
            new l4().B2(fragmentActivity.Z(), null);
        } catch (IllegalStateException unused) {
        }
    }

    public void M2() {
        TextView textView;
        View s0 = s0();
        ServerRecord r = n1.w().r();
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
            Window window = q2.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
                q2.setCanceledOnTouchOutside(false);
            }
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
            n1.w().P(this, H());
            this.K0 = d.ALLOC;
        } else if (n1.w().r() == null) {
            n2();
        }
        M2();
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
        if (n1.w().Q() == n1.e.FAST_ALLOC) {
            n1.w().D();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // n1.c
    public void t() {
        Settings.m("Registration.FirstRun", false);
        n2();
        ServersListFragment.U2(this.N0);
    }

    @Override // n1.c
    public void c() {
    }

    public static /* synthetic */ void H2(int i, int i2, Object obj) {
    }
}
