package net.metaquotes.metatrader4.ui.charts;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.ContextMenu;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import defpackage.c03;
import defpackage.d82;
import defpackage.h02;
import defpackage.hl3;
import defpackage.jg2;
import defpackage.kf1;
import defpackage.ml1;
import defpackage.qw0;
import defpackage.sw0;
import defpackage.tl;
import defpackage.u20;
import defpackage.wl;
import defpackage.wx1;
import defpackage.y20;
import defpackage.yl;
import defpackage.yw1;
import java.util.IllegalFormatException;
import net.metaquotes.channels.ChatMessage;
import net.metaquotes.common.ui.Toolbar;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.ChartRenderer;
import net.metaquotes.metatrader4.terminal.Publisher;
import net.metaquotes.metatrader4.tools.ExceptionHandler;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.types.ChartColorInfo;
import net.metaquotes.metatrader4.ui.charts.ChartsFragment;
import net.metaquotes.metatrader4.ui.charts.g;
import net.metaquotes.metatrader4.ui.common.EmptyDataStub;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChartsFragment extends net.metaquotes.metatrader4.ui.charts.e implements View.OnClickListener, View.OnTouchListener {
    private static boolean f1 = false;
    private static boolean g1 = false;
    private qw0 J0;
    private boolean K0;
    private final Handler L0;
    private GestureDetector M0;
    private kf1 N0;
    private final a O0;
    private final d P0;
    private boolean Q0;
    private tl R0;
    private g S0;
    private wl T0;
    private ActionMode U0;
    jg2 V0;
    h02 W0;
    private final Runnable X0;
    private final d82 Y0;
    private final d82 Z0;
    private final d82 a1;
    private final d82 b1;
    private final d82 c1;
    private final d82 d1;
    private final b e1;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class a extends GestureDetector.SimpleOnGestureListener implements Runnable {
        private float m;
        private float n;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: net.metaquotes.metatrader4.ui.charts.ChartsFragment$a$a, reason: collision with other inner class name */
        class ActionModeCallbackC0143a implements ActionMode.Callback {
            private boolean a = true;
            final /* synthetic */ String b;

            ActionModeCallbackC0143a(String str) {
                this.b = str;
            }

            @Override // android.view.ActionMode.Callback
            public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                String str;
                if (menuItem == null) {
                    return false;
                }
                net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
                int itemId = menuItem.getItemId();
                if (itemId == R.id.action_mode_edit) {
                    if (this.b != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("EXTRA_OBJECT_NAME", this.b);
                        ChartsFragment.this.V0.d(ml1.j() ? R.id.content_dialog : R.id.content, R.id.nav_object_info, bundle);
                        ChartsFragment.this.U0 = null;
                        this.a = false;
                        actionMode.finish();
                    }
                    return true;
                }
                if (itemId != R.id.menu_action_delete) {
                    return false;
                }
                if (r0 != null && (str = this.b) != null) {
                    r0.c0(str);
                    r0.b(3002);
                    actionMode.finish();
                    ChartsFragment.this.U0 = null;
                }
                return true;
            }

            @Override // android.view.ActionMode.Callback
            public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                u20 u20Var = new u20(ChartsFragment.this.R1());
                actionMode.setTitle(this.b);
                MenuItem add = menu.add(0, R.id.action_mode_edit, 0, R.string.menu_edit);
                add.setShowAsAction(2);
                add.setIcon(u20Var.a(R.drawable.ic_edit));
                MenuItem add2 = menu.add(0, R.id.menu_action_delete, 0, R.string.delete);
                add2.setShowAsAction(2);
                add2.setIcon(u20Var.a(R.drawable.ic_delete));
                return true;
            }

            @Override // android.view.ActionMode.Callback
            public void onDestroyActionMode(ActionMode actionMode) {
                if (ChartsFragment.this.K0 && this.a) {
                    ChartsFragment.this.l3();
                }
                ChartsFragment.this.U0 = null;
            }

            @Override // android.view.ActionMode.Callback
            public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                return true;
            }
        }

        private void a(String str) {
            Toolbar t2 = ChartsFragment.this.t2();
            if (t2 == null) {
                return;
            }
            ChartsFragment.this.U0 = t2.startActionMode(new ActionModeCallbackC0143a(str));
            ChartsFragment.this.m3();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            View findViewById;
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 != null && r0.historyChartCursorMode() == 1000) {
                View s0 = ChartsFragment.this.s0();
                if (s0 != null && (findViewById = s0.findViewById(R.id.icon_current_object)) != null) {
                    findViewById.setVisibility(8);
                }
                r0.historyChartPointerDown(motionEvent.getX(), motionEvent.getY());
                return true;
            }
            if (ChartsFragment.this.U0 != null) {
                ChartsFragment.this.U0.finish();
                ChartsFragment.this.U0 = null;
                ChartsFragment.this.Q0 = true;
                return true;
            }
            if (r0 != null) {
                r0.historyChartPointerDown(motionEvent.getX(), motionEvent.getY());
            }
            ChartsFragment.this.L0.postDelayed(this, ViewConfiguration.getLongPressTimeout());
            this.m = motionEvent.getX();
            this.n = motionEvent.getY();
            if (ChartsFragment.this.e1 != null) {
                ChartsFragment.this.e1.a();
            }
            ChartsFragment.this.Q0 = false;
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (ChartsFragment.this.e1 != null) {
                ChartsFragment.this.e1.b(ChartsFragment.this.H(), f);
            }
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 != null && ChartsFragment.this.e1 != null && r0.historyChartCursorMode() == 0) {
                ChartsFragment.this.e1.run();
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            ChartsFragment.this.L0.removeCallbacks(this);
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (ChartsFragment.this.K0) {
                ChartsFragment.this.I3(false);
            }
            if (r0 != null && ChartsFragment.this.J0 != null) {
                if (f == 0.0f && f2 == 0.0f) {
                    return true;
                }
                r0.historyChartMove(motionEvent.getX(), motionEvent.getY(), motionEvent2.getX(), motionEvent2.getY(), f, f2);
                ChartsFragment.this.J0.b();
            }
            if (ChartsFragment.this.K0) {
                ChartsFragment.this.I3(false);
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            ChartsFragment.this.L0.removeCallbacks(this);
            if (ChartsFragment.this.Q0) {
                return true;
            }
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 != null && ChartsFragment.this.J0 != null && r0.historyChartClick(motionEvent.getX(), motionEvent.getY())) {
                ChartsFragment.this.J0.b();
                return true;
            }
            if (ChartsFragment.this.K0) {
                if (r0 == null || (r0.historyChartCursorMode() == 0 && !ChartsFragment.this.Q0)) {
                    ChartsFragment.this.I3(!r5.r3());
                }
            } else if (r0 == null || (r0.historyChartCursorMode() == 0 && r0.X() >= 1)) {
                ChartsFragment.this.L3(motionEvent.getX(), motionEvent.getY());
            }
            if (r0 != null && r0.historyChartCursorMode() == 2000 && r0.X() >= 1) {
                r0.historyChartCursorMode(0);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ChartsFragment.this.Q0) {
                return;
            }
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 != null && r0.historyChartCursorMode() == 0) {
                String objectTapTest = r0.objectTapTest(this.m, this.n);
                if (objectTapTest != null) {
                    a(objectTapTest);
                } else {
                    r0.historyChartCursorMode(2000);
                }
            }
            ChartsFragment.this.Q0 = true;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class b implements Runnable {
        private int m;
        private Scroller n;

        public void a() {
            Scroller scroller = this.n;
            if (scroller != null) {
                scroller.forceFinished(true);
            }
            ChartsFragment.this.L0.removeCallbacks(this);
            this.m = 0;
        }

        public void b(Context context, float f) {
            if (f < 0.0f) {
                this.m = 1;
            } else if (f > 0.0f) {
                this.m = -1;
            } else {
                this.m = 0;
            }
            if (this.n == null && context != null) {
                this.n = new Scroller(context);
            }
            Scroller scroller = this.n;
            if (scroller != null) {
                scroller.fling(0, 0, (int) f, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (this.n.computeScrollOffset() && r0 != null && ChartsFragment.this.J0 != null) {
                if (!r0.historyChartMove(0.0f, 0.0f, 0.0f, 0.0f, ((this.m * this.n.getCurrVelocity()) * 10.0f) / 1000.0f, 0.0f)) {
                    this.n.forceFinished(true);
                }
                ChartsFragment.this.J0.b();
            }
            if (!this.n.isFinished()) {
                ChartsFragment.this.L0.postDelayed(this, 10L);
            } else if (r0 != null) {
                r0.historyChartStopMove();
                if (ChartsFragment.this.J0 != null) {
                    ChartsFragment.this.J0.b();
                }
            }
        }

        private b() {
            this.m = 0;
            this.n = null;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class c implements AdapterView.OnItemClickListener {
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            if (ChartsFragment.this.R0 == null) {
                return;
            }
            Integer num = (Integer) ChartsFragment.this.R0.getItem(i);
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 == null) {
                return;
            }
            r0.historyChartPeriod(num.intValue());
            if (ChartsFragment.this.J0 != null) {
                ChartsFragment.this.J0.b();
            }
            ChartsFragment.this.I3(false);
        }

        private c() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class d extends kf1.b {
        private int a;
        private float b;

        @Override // kf1.a
        public boolean a(kf1 kf1Var) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (ChartsFragment.this.J0 == null || r0 == null) {
                return false;
            }
            float b = (((kf1Var.b() / this.b) - 1.0f) * 1.5f) + 1.0f;
            r0.historyChartScaleSet(this.a * (((double) Math.abs(1.0f - b)) >= 0.05d ? b : 1.0f));
            ChartsFragment.this.J0.b();
            if (!ChartsFragment.this.K0) {
                return true;
            }
            ChartsFragment.this.I3(false);
            return true;
        }

        @Override // kf1.a
        public void b(kf1 kf1Var) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (ChartsFragment.this.J0 == null || r0 == null) {
                return;
            }
            r0.historyChartScale(0.0f, -3.0f);
            ChartsFragment.this.J0.b();
        }

        @Override // kf1.a
        public boolean c(kf1 kf1Var) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (ChartsFragment.this.J0 == null || r0 == null) {
                return false;
            }
            this.b = kf1Var.d();
            this.a = r0.historyChartScale();
            r0.historyChartScale(kf1Var.c(), -2.0f);
            r0.historyChartScaleSet(this.a);
            ChartsFragment.this.J0.b();
            ChartsFragment.this.Q0 = true;
            return true;
        }

        private d() {
            this.a = 0;
            this.b = 0.0f;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class e implements AdapterView.OnItemClickListener {
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            switch (i) {
                case 0:
                    ChartsFragment.this.M3(view, 0, -view.getHeight());
                    break;
                case 1:
                    if (r0 != null) {
                        String Y = r0.Y();
                        MQString mQString = new MQString();
                        mQString.a(Y);
                        if (Y != null && r0.selectedIsTradable(mQString)) {
                            ChartsFragment.this.W0.g(Y);
                            break;
                        }
                    }
                    break;
                case 2:
                    ChartsFragment.this.n3();
                    break;
                case 3:
                    ChartsFragment.this.D3();
                    break;
                case 4:
                    ChartsFragment.this.E3();
                    break;
                case 5:
                    if (r0 != null) {
                        r0.historyChartMode(0);
                    }
                    if (ChartsFragment.this.J0 != null) {
                        ChartsFragment.this.J0.b();
                        break;
                    }
                    break;
                case 6:
                    if (r0 != null) {
                        r0.historyChartMode(1);
                    }
                    if (ChartsFragment.this.J0 != null) {
                        ChartsFragment.this.J0.b();
                        break;
                    }
                    break;
                case 7:
                    if (r0 != null) {
                        r0.historyChartMode(2);
                    }
                    if (ChartsFragment.this.J0 != null) {
                        ChartsFragment.this.J0.b();
                        break;
                    }
                    break;
            }
            ChartsFragment.this.I3(false);
        }

        private e() {
        }
    }

    public ChartsFragment() {
        super(2);
        this.J0 = null;
        this.L0 = new Handler();
        this.O0 = new a();
        this.P0 = new d();
        this.S0 = null;
        this.T0 = null;
        this.X0 = new Runnable() { // from class: zl
            @Override // java.lang.Runnable
            public final void run() {
                ChartsFragment.this.t3();
            }
        };
        this.Y0 = new d82() { // from class: am
            @Override // defpackage.d82
            public final void a(int i, int i2, Object obj) {
                ChartsFragment.this.u3(i, i2, obj);
            }
        };
        this.Z0 = new d82() { // from class: bm
            @Override // defpackage.d82
            public final void a(int i, int i2, Object obj) {
                ChartsFragment.this.v3(i, i2, obj);
            }
        };
        this.a1 = new d82() { // from class: cm
            @Override // defpackage.d82
            public final void a(int i, int i2, Object obj) {
                ChartsFragment.this.x3(i, i2, obj);
            }
        };
        this.b1 = new d82() { // from class: dm
            @Override // defpackage.d82
            public final void a(int i, int i2, Object obj) {
                ChartsFragment.this.y3(i, i2, obj);
            }
        };
        this.c1 = new d82() { // from class: em
            @Override // defpackage.d82
            public final void a(int i, int i2, Object obj) {
                ChartsFragment.this.z3(i, i2, obj);
            }
        };
        this.d1 = new d82() { // from class: fm
            @Override // defpackage.d82
            public final void a(int i, int i2, Object obj) {
                ChartsFragment.this.A3(i, i2, obj);
            }
        };
        this.e1 = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A3(int i, int i2, Object obj) {
        View s0 = s0();
        if (s0 != null) {
            o3(s0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B3(net.metaquotes.metatrader4.terminal.a aVar, int i) {
        if (i == R.id.menu_indicators) {
            n3();
        } else if (i == R.id.menu_cross) {
            E3();
        } else if (i == R.id.menu_objects) {
            D3();
        } else if (i == R.id.submenu_period_m1) {
            aVar.historyChartPeriod(1);
        } else if (i == R.id.submenu_period_m5) {
            aVar.historyChartPeriod(5);
        } else if (i == R.id.submenu_period_m15) {
            aVar.historyChartPeriod(15);
        } else if (i == R.id.submenu_period_m30) {
            aVar.historyChartPeriod(30);
        } else if (i == R.id.submenu_period_h1) {
            aVar.historyChartPeriod(60);
        } else if (i == R.id.submenu_period_h4) {
            aVar.historyChartPeriod(240);
        } else if (i == R.id.submenu_period_d1) {
            aVar.historyChartPeriod(1440);
        } else if (i == R.id.submenu_period_w1) {
            aVar.historyChartPeriod(10080);
        } else if (i == R.id.submenu_period_mn) {
            aVar.historyChartPeriod(43200);
        }
        qw0 qw0Var = this.J0;
        if (qw0Var != null) {
            qw0Var.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C3(int i) {
        int itemId = (int) this.T0.getItemId(i);
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        r0.historyChartSymbol(itemId);
        qw0 qw0Var = this.J0;
        if (qw0Var != null) {
            qw0Var.b();
        }
        v2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D3() {
        this.V0.d(ml1.j() ? R.id.content_dialog : R.id.content, R.id.nav_objects, new wx1().b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E3() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        FragmentActivity H = H();
        if (r0 == null || H == null) {
            return;
        }
        View findViewById = H.findViewById(R.id.chart_button_cross_off);
        if (r0.historyChartCursorMode() == 1) {
            r0.historyChartCursorMode(0);
            if (findViewById != null) {
                findViewById.setVisibility(8);
            }
        } else {
            r0.historyChartCursorMode(1);
            if ((ml1.j() || this.K0) && findViewById != null) {
                K3(findViewById);
            }
        }
        qw0 qw0Var = this.J0;
        if (qw0Var != null) {
            qw0Var.b();
        }
        if (this.K0) {
            I3(false);
        }
        v2();
    }

    private boolean F3() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null && r0.networkConnectionState() == 3 && r0.tradeAllowed()) {
            String Y = r0.Y();
            MQString mQString = new MQString();
            mQString.a(Y);
            if (Y != null && r0.selectedIsTradable(mQString)) {
                mQString.e();
                this.W0.g(Y);
                return true;
            }
            mQString.e();
        }
        return false;
    }

    private void G3(View view) {
        if (this.J0 != null) {
            return;
        }
        o3(view);
    }

    private void H3(boolean z) {
        ViewGroup viewGroup;
        View s0 = s0();
        if (s0 == null || (viewGroup = (ViewGroup) s0.findViewById(R.id.chart_buttons)) == null) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (i == 0 && childAt.isEnabled() == z) {
                return;
            }
            childAt.setEnabled(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I3(boolean z) {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        View findViewById = s0.findViewById(R.id.left_panel);
        View findViewById2 = s0.findViewById(R.id.right_panel);
        if (!z) {
            if (findViewById != null) {
                findViewById.setVisibility(8);
            }
            if (findViewById2 != null) {
                findViewById2.setVisibility(8);
            }
            this.L0.removeCallbacks(this.X0);
            return;
        }
        if (r3()) {
            return;
        }
        if (findViewById != null) {
            findViewById.setVisibility(0);
        }
        if (findViewById2 != null) {
            findViewById2.setVisibility(0);
        }
        this.L0.postDelayed(this.X0, 8000L);
    }

    private void J3() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        ChartColorInfo historyChartGetCurrentColors = r0.historyChartGetCurrentColors();
        boolean a2 = y20.a(R1());
        boolean z = g1 != a2;
        if (!f1 || z) {
            r0.historyChartColorScheme(historyChartGetCurrentColors, a2);
            r0.b(3002);
            f1 = true;
            g1 = a2;
        }
    }

    private void K3(View view) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (view == null || r0 == null) {
            return;
        }
        int historyChartBorderRight = r0.historyChartBorderRight();
        float f = view.getContext().getResources().getDisplayMetrics().density;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        float f2 = f * 4.0f;
        layoutParams.setMargins(0, ((int) f2) + 2, (int) (historyChartBorderRight + f2), 0);
        view.setLayoutParams(layoutParams);
        view.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L3(float f, float f2) {
        FragmentActivity H;
        View view = (View) this.J0;
        if (view == null || g.a() || (H = H()) == null) {
            return;
        }
        float c2 = ml1.c(120.0f, H.getResources());
        if (f < c2) {
            f = c2;
        }
        if (f > view.getWidth() - c2) {
            f = view.getWidth() - c2;
        }
        if (f2 < c2) {
            f2 = c2;
        }
        if (f2 > view.getHeight() - c2) {
            f2 = view.getHeight() - c2;
        }
        final net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        g gVar = new g(H);
        this.S0 = gVar;
        gVar.b(new g.b() { // from class: net.metaquotes.metatrader4.ui.charts.b
            @Override // net.metaquotes.metatrader4.ui.charts.g.b
            public final void a(int i) {
                ChartsFragment.this.B3(r0, i);
            }
        });
        this.S0.c(H.getResources(), view, f, f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M3(View view, int i, int i2) {
        if (this.T0 == null) {
            return;
        }
        hl3 hl3Var = new hl3(R1());
        hl3Var.a(this.T0);
        hl3Var.b(new hl3.a() { // from class: hm
            @Override // hl3.a
            public final void a(int i3) {
                ChartsFragment.this.C3(i3);
            }
        });
        G2(hl3Var, view, i, i2);
    }

    private void N3() {
        View findViewById;
        boolean z = s3() && !ml1.j();
        this.K0 = z;
        if (z) {
            l3();
            p3(true);
        } else {
            m3();
            p3(false);
        }
        g gVar = this.S0;
        if (gVar != null && gVar.isShowing()) {
            this.S0.dismiss();
        }
        View s0 = s0();
        if (s0 != null && !ml1.j() && (findViewById = s0.findViewById(R.id.chart_buttons)) != null) {
            findViewById.setVisibility(this.K0 ? 8 : 0);
        }
        if (ml1.j()) {
            return;
        }
        try {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (!this.K0) {
                H().findViewById(R.id.chart_button_cross_off).setVisibility(8);
            } else {
                if (r0 == null || r0.historyChartCursorMode() != 1) {
                    return;
                }
                K3(H().findViewById(R.id.chart_button_cross_off));
            }
        } catch (NullPointerException unused) {
        }
    }

    private void O3(int i) {
        FragmentActivity H = H();
        if (H != null) {
            H.invalidateOptionsMenu();
        }
        View s0 = s0();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (s0 == null || r0 == null) {
            return;
        }
        J3();
        TextView textView = (TextView) s0.findViewById(R.id.chart_info);
        View findViewById = s0.findViewById(R.id.loading_progress);
        TextView textView2 = (TextView) s0.findViewById(R.id.loading_text);
        View findViewById2 = s0.findViewById(R.id.chart_button_order);
        View findViewById3 = s0.findViewById(R.id.chart_buttons);
        EmptyDataStub emptyDataStub = (EmptyDataStub) s0.findViewById(R.id.empty_data_stub);
        if (textView == null || findViewById == null || textView2 == null) {
            return;
        }
        if (emptyDataStub != null) {
            if (r0.accountsTotal() > 0) {
                emptyDataStub.g();
            } else {
                emptyDataStub.h(EmptyDataStub.a.o);
            }
        }
        int i2 = 8;
        boolean z = false;
        if (!r0.accountsIsBasesVisible()) {
            findViewById.setVisibility(8);
            textView2.setVisibility(8);
            textView.setVisibility(8);
            if (findViewById3 != null && findViewById3.getVisibility() == 0) {
                if (this.K0) {
                    I3(false);
                } else {
                    H3(false);
                }
            }
            Q3(false);
            return;
        }
        if (i == 0) {
            findViewById.setVisibility(8);
            textView2.setVisibility(8);
            textView.setVisibility(8);
            if (findViewById3 == null || findViewById3.getVisibility() != 0) {
                return;
            }
            if (this.K0) {
                I3(false);
                return;
            } else {
                H3(false);
                return;
            }
        }
        if (i == 1) {
            textView2.setTextColor(r0.historyChartTextColor());
            i2 = 0;
        } else if (i != 3) {
            return;
        }
        textView.setVisibility(0);
        H3(true);
        Q3(true);
        String Y = r0.Y();
        if (Y != null) {
            StringBuilder sb = new StringBuilder(Y);
            sb.append(", ");
            c03.m(sb, r0.W());
            textView.setText(sb.toString());
            textView.setTextColor(r0.historyChartTextColor());
        } else {
            textView.setText("");
        }
        if (findViewById2 != null) {
            if (r0.tradeAllowed() && r0.Z()) {
                z = true;
            }
            findViewById2.setEnabled(z);
        }
        findViewById.setVisibility(i2);
        textView2.setVisibility(i2);
    }

    public static /* synthetic */ void Q2(View view) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.historyChartCursorMode(0);
            view.setVisibility(8);
        }
    }

    private void Q3(boolean z) {
        View s0 = s0();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (s0 == null || r0 == null) {
            return;
        }
        int historyChartCursorMode = r0.historyChartCursorMode();
        Spinner spinner = (Spinner) s0.findViewById(R.id.chart_button_zoom);
        if (spinner != null) {
            spinner.setSelection(r0.historyChartScale());
            spinner.setEnabled(z);
        }
        View findViewById = s0.findViewById(R.id.chart_button_indicators);
        if (findViewById != null) {
            findViewById.setEnabled(z);
        }
        View findViewById2 = s0.findViewById(R.id.chart_button_refresh);
        if (findViewById2 != null) {
            findViewById2.setEnabled(z);
        }
        ImageButton imageButton = (ImageButton) s0.findViewById(R.id.chart_button_cross);
        if (imageButton != null) {
            imageButton.setSelected(historyChartCursorMode == 1);
        }
        ImageButton imageButton2 = (ImageButton) s0.findViewById(R.id.chart_button_cross_off);
        if (imageButton2 != null) {
            if (historyChartCursorMode == 0 && imageButton2.isShown()) {
                imageButton2.setVisibility(8);
                return;
            }
            if (historyChartCursorMode == 1) {
                if ((this.K0 || ml1.j()) && !imageButton2.isShown()) {
                    K3(imageButton2);
                } else {
                    if (this.K0 || ml1.j() || !imageButton2.isShown()) {
                        return;
                    }
                    imageButton2.setVisibility(8);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l3() {
        Toolbar t2 = t2();
        if (t2 != null) {
            t2.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m3() {
        Toolbar t2 = t2();
        if (t2 != null) {
            t2.o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n3() {
        this.V0.d(ml1.j() ? R.id.content_dialog : R.id.content, R.id.nav_chart_windows, new yl().b());
    }

    private void o3(View view) {
        ChartRenderer a0;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        FragmentActivity H = H();
        if (r0 == null || view == null || (a0 = r0.a0()) == null || H == null) {
            return;
        }
        this.J0 = q3(R1(), a0);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.chart_container);
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            viewGroup.addView((View) this.J0);
        }
        GestureDetector gestureDetector = new GestureDetector(H, this.O0);
        this.M0 = gestureDetector;
        gestureDetector.setIsLongpressEnabled(true);
        this.N0 = new kf1(H, this.P0);
        ((View) this.J0).setOnTouchListener(this);
        ((View) this.J0).setOnClickListener(this);
        O1((View) this.J0);
    }

    private void p3(boolean z) {
        FragmentActivity H = H();
        if (H == null || H.getWindow() == null) {
            return;
        }
        if (z) {
            u2();
        } else {
            H2();
        }
    }

    private sw0 q3(Context context, ChartRenderer chartRenderer) {
        sw0 sw0Var = new sw0(context, chartRenderer);
        sw0Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        chartRenderer.h(1);
        ExceptionHandler.i("Texture");
        return sw0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r3() {
        View findViewById;
        View findViewById2;
        View s0 = s0();
        return (s0 == null || (findViewById = s0.findViewById(R.id.period_list)) == null || !findViewById.isShown() || (findViewById2 = s0.findViewById(R.id.toolbar_list)) == null || !findViewById2.isShown()) ? false : true;
    }

    private boolean s3() {
        try {
            return i0().getConfiguration().orientation == 2;
        } catch (IllegalStateException e2) {
            Journal.add("Charts", "get screen orientation failed [" + e2.getMessage() + "]");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t3() {
        I3(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u3(int i, int i2, Object obj) {
        qw0 qw0Var = this.J0;
        if (qw0Var != null) {
            qw0Var.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v3(int i, int i2, Object obj) {
        qw0 qw0Var = this.J0;
        if (qw0Var != null) {
            qw0Var.b();
        }
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            O3(r0.X());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w3(Activity activity) {
        try {
            Toast makeText = Toast.makeText(H(), String.format(activity.getString(R.string.object_add_limit), Integer.valueOf(ChatMessage.OVERRIDE)), 1);
            if (makeText != null) {
                makeText.show();
            }
        } catch (NullPointerException | IllegalFormatException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x3(int i, int i2, Object obj) {
        final FragmentActivity H = H();
        if (H == null) {
            return;
        }
        H.runOnUiThread(new Runnable() { // from class: im
            @Override // java.lang.Runnable
            public final void run() {
                ChartsFragment.this.w3(H);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y3(int i, int i2, Object obj) {
        O3(i);
        v2();
        qw0 qw0Var = this.J0;
        if (qw0Var != null) {
            qw0Var.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z3(int i, int i2, Object obj) {
        wl wlVar = this.T0;
        if (wlVar != null) {
            wlVar.a();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public boolean N0(MenuItem menuItem) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        int itemId = menuItem.getItemId();
        if (itemId == R.id.menu_new_order) {
            return F3();
        }
        if (itemId == R.id.menu_indicators) {
            n3();
            return true;
        }
        if (itemId != R.id.menu_refresh) {
            return false;
        }
        if (r0 != null) {
            r0.historySync();
        }
        return true;
    }

    public void P3() {
        View findViewById;
        View s0 = s0();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || r0.historyChartCursorMode() != 1000 || s0 == null || (findViewById = s0.findViewById(R.id.icon_current_object)) == null) {
            return;
        }
        try {
            ((ImageView) findViewById).setImageResource(yw1.a(r0.objectSelected()));
        } catch (NullPointerException unused) {
        }
        findViewById.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) findViewById.getLayoutParams();
        layoutParams.setMargins(0, 1, (int) (ml1.b(63.0f) + 1.0f), 0);
        findViewById.setLayoutParams(layoutParams);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_charts, viewGroup, false);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        Object obj = this.J0;
        if (obj instanceof View) {
            j2((View) obj);
        }
        this.J0 = null;
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return false;
        }
        int itemId = menuItem.getItemId();
        if (itemId == R.id.menu_new_order) {
            if (r0.networkConnectionState() == 3 && r0.tradeAllowed()) {
                String Y = r0.Y();
                MQString mQString = new MQString();
                mQString.a(Y);
                if (Y != null && r0.selectedIsTradable(mQString) && r0.tradeAllowed()) {
                    this.W0.g(Y);
                    return true;
                }
            }
            return false;
        }
        if (itemId == R.id.menu_indicators) {
            n3();
            return true;
        }
        if (itemId == R.id.menu_objects) {
            D3();
            return true;
        }
        if (itemId == R.id.chart_symbol) {
            M3(Q1().findViewById(R.id.chart_symbol), 0, 0);
            return true;
        }
        if (itemId == R.id.menu_chart_refresh) {
            r0.historySync();
            return true;
        }
        if (itemId != R.id.menu_cross) {
            return false;
        }
        E3();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void e1() {
        super.e1();
        qw0 qw0Var = this.J0;
        if (qw0Var != null) {
            qw0Var.c();
        }
        if (net.metaquotes.metatrader4.terminal.a.r0() == null) {
            return;
        }
        Publisher.unsubscribe(3000, this.Y0);
        Publisher.unsubscribe(3001, this.b1);
        Publisher.unsubscribe(32764, this.b1);
        Publisher.unsubscribe(32762, this.d1);
        Publisher.unsubscribe(3002, this.Z0);
        Publisher.unsubscribe(3003, this.a1);
        Publisher.unsubscribe(9100, this.c1);
        if (ml1.j()) {
            return;
        }
        m3();
        p3(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void j1() {
        super.j1();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        O3(r0.X());
        qw0 qw0Var = this.J0;
        if (qw0Var != null) {
            qw0Var.a();
            this.J0.b();
        }
        wl wlVar = this.T0;
        if (wlVar != null) {
            wlVar.a();
        }
        Publisher.subscribe(3000, this.Y0);
        Publisher.subscribe(3001, this.b1);
        Publisher.subscribe(32764, this.b1);
        Publisher.subscribe(32762, this.d1);
        Publisher.subscribe(3002, this.Z0);
        Publisher.subscribe(3003, this.a1);
        Publisher.subscribe(9100, this.c1);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        C2();
        N3();
        I3(false);
        if (this.J0 == null) {
            o3(s0());
            if (this.J0 == null) {
                Journal.add("ChartView", "create surface failed");
            }
        }
        P3();
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        if (net.metaquotes.metatrader4.terminal.a.r0() == null) {
            return;
        }
        if (this.K0) {
            m3();
        }
        ActionMode actionMode = this.U0;
        if (actionMode != null) {
            actionMode.finish();
            this.U0 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.oc, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n1(android.view.View r5, android.os.Bundle r6) {
        /*
            r4 = this;
            super.n1(r5, r6)
            r6 = 1
            r0 = 0
            android.content.res.Resources r1 = r4.i0()     // Catch: java.lang.IllegalStateException -> L14
            android.content.res.Configuration r1 = r1.getConfiguration()     // Catch: java.lang.IllegalStateException -> L14
            int r1 = r1.orientation     // Catch: java.lang.IllegalStateException -> L14
            r2 = 2
            if (r1 != r2) goto L34
            r1 = r6
            goto L35
        L14:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "get screen orientation failed ["
            r2.append(r3)
            java.lang.String r1 = r1.getMessage()
            r2.append(r1)
            java.lang.String r1 = "]"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "Charts"
            net.metaquotes.metatrader4.tools.Journal.add(r2, r1)
        L34:
            r1 = r0
        L35:
            boolean r2 = defpackage.ml1.j()
            if (r2 != 0) goto L3e
            if (r1 == 0) goto L3e
            goto L3f
        L3e:
            r6 = r0
        L3f:
            r4.K0 = r6
            androidx.fragment.app.FragmentActivity r6 = r4.H()
            if (r6 != 0) goto L48
            goto Lae
        L48:
            wl r0 = new wl
            r0.<init>(r6)
            r4.T0 = r0
            r6 = 2131363187(0x7f0a0573, float:1.8346176E38)
            android.view.View r6 = r5.findViewById(r6)
            android.widget.ListView r6 = (android.widget.ListView) r6
            r0 = 0
            if (r6 == 0) goto L6f
            net.metaquotes.metatrader4.ui.charts.h r1 = new net.metaquotes.metatrader4.ui.charts.h
            androidx.fragment.app.FragmentActivity r2 = r4.H()
            r1.<init>(r2)
            r6.setAdapter(r1)
            net.metaquotes.metatrader4.ui.charts.ChartsFragment$e r1 = new net.metaquotes.metatrader4.ui.charts.ChartsFragment$e
            r1.<init>()
            r6.setOnItemClickListener(r1)
        L6f:
            r6 = 2131362841(0x7f0a0419, float:1.8345474E38)
            android.view.View r6 = r5.findViewById(r6)
            android.widget.ListView r6 = (android.widget.ListView) r6
            if (r6 == 0) goto L90
            tl r1 = new tl
            androidx.fragment.app.FragmentActivity r2 = r4.H()
            r1.<init>(r2)
            r4.R0 = r1
            r6.setAdapter(r1)
            net.metaquotes.metatrader4.ui.charts.ChartsFragment$c r1 = new net.metaquotes.metatrader4.ui.charts.ChartsFragment$c
            r1.<init>()
            r6.setOnItemClickListener(r1)
        L90:
            r6 = 2131362095(0x7f0a012f, float:1.834396E38)
            android.view.View r6 = r5.findViewById(r6)
            r6.setOnClickListener(r4)
            r4.G3(r5)
            r6 = 2131362394(0x7f0a025a, float:1.8344567E38)
            android.view.View r5 = r5.findViewById(r6)
            if (r5 == 0) goto Lae
            gm r6 = new gm
            r6.<init>()
            r5.setOnClickListener(r6)
        Lae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.ui.charts.ChartsFragment.n1(android.view.View, android.os.Bundle):void");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.chart_button_refresh) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 != null) {
                r0.historySync();
                return;
            }
            return;
        }
        if (id == R.id.chart_button_order) {
            F3();
            return;
        }
        if (id == R.id.chart_button_cross_off) {
            net.metaquotes.metatrader4.terminal.a r02 = net.metaquotes.metatrader4.terminal.a.r0();
            ImageButton imageButton = (ImageButton) view;
            if (r02 == null) {
                return;
            }
            r02.historyChartCursorMode(0);
            imageButton.setVisibility(8);
            qw0 qw0Var = this.J0;
            if (qw0Var != null) {
                qw0Var.b();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        N3();
        I3(false);
        P3();
    }

    @Override // androidx.fragment.app.Fragment, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        String Y;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || ml1.j() || (Y = r0.Y()) == null || TextUtils.isEmpty(Y)) {
            return;
        }
        StringBuilder sb = new StringBuilder(Y);
        sb.append(", ");
        c03.m(sb, r0.W());
        contextMenu.setHeaderTitle(sb.toString());
        contextMenu.add(0, R.id.menu_new_order, 1, R.string.new_order).setEnabled(r0.Z());
        contextMenu.add(0, R.id.menu_refresh, 1, R.string.chart_refresh);
        contextMenu.add(0, R.id.menu_indicators, 1, R.string.indicators);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r7, android.view.MotionEvent r8) {
        /*
            r6 = this;
            int r7 = r8.getAction()
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0()
            r1 = 0
            if (r0 != 0) goto Ld
            r2 = r1
            goto L11
        Ld:
            int r2 = r0.historyChartCursorMode()
        L11:
            r7 = r7 & 255(0xff, float:3.57E-43)
            r3 = 1
            if (r7 == r3) goto L21
            r4 = 3
            if (r7 == r4) goto L1a
            goto L32
        L1a:
            android.os.Handler r4 = r6.L0
            net.metaquotes.metatrader4.ui.charts.ChartsFragment$a r5 = r6.O0
            r4.removeCallbacks(r5)
        L21:
            qw0 r4 = r6.J0
            if (r4 == 0) goto L32
            if (r0 == 0) goto L32
            if (r2 != r3) goto L2a
            goto L32
        L2a:
            r0.historyChartStopMove()
            qw0 r4 = r6.J0
            r4.b()
        L32:
            if (r2 != 0) goto L45
            kf1 r2 = r6.N0
            if (r2 == 0) goto L45
            boolean r1 = r2.h(r8)
            kf1 r2 = r6.N0
            boolean r2 = r2.g()
            if (r2 == 0) goto L45
            return r1
        L45:
            android.view.GestureDetector r2 = r6.M0
            if (r2 == 0) goto L4d
            boolean r1 = r2.onTouchEvent(r8)     // Catch: java.lang.Throwable -> L4d
        L4d:
            if (r0 == 0) goto L5c
            if (r7 != r3) goto L5c
            float r7 = r8.getX()
            float r8 = r8.getY()
            r0.historyChartPointerUp(r7, r8)
        L5c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.ui.charts.ChartsFragment.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // defpackage.oc
    protected boolean p2() {
        return false;
    }

    @Override // defpackage.oc
    public void x2(Menu menu, MenuInflater menuInflater) {
        super.x2(menu, menuInflater);
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        int X = r0.X();
        u20 u20Var = new u20(N());
        int i = r0.historyChartCursorMode() == 1 ? R.drawable.ic_chart_move : R.drawable.ic_chart_cross;
        MenuItem add = menu.add(0, R.id.menu_cross, 0, R.string.cross);
        add.setIcon(u20Var.d(i));
        add.setShowAsAction(2);
        add.setEnabled(X != 0);
        MenuItem add2 = menu.add(0, R.id.menu_indicators, 0, R.string.indicators);
        add2.setIcon(u20Var.d(R.drawable.ic_chart_indicator));
        add2.setShowAsAction(2);
        add2.setEnabled(X != 0);
        MenuItem add3 = menu.add(0, R.id.menu_objects, 0, R.string.objects_title);
        add3.setIcon(u20Var.d(R.drawable.ic_objects));
        add3.setShowAsAction(2);
        add3.setEnabled(X != 0);
        MenuItem add4 = menu.add(0, R.id.chart_symbol, 0, R.string.symbol);
        add4.setIcon(u20Var.d(R.drawable.ic_change_symbol));
        add4.setShowAsAction(2);
        add4.setEnabled(X != 0);
        MenuItem add5 = menu.add(0, R.id.menu_new_order, 0, R.string.new_order);
        add5.setIcon(u20Var.d(R.drawable.ic_actionbar_new_order));
        add5.setShowAsAction(2);
        add5.setEnabled(r0.tradeAllowed() && r0.Z());
    }
}
