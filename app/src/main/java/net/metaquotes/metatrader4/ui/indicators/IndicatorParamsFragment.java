package net.metaquotes.metatrader4.ui.indicators;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.az0;
import defpackage.bz0;
import defpackage.cz0;
import defpackage.d01;
import defpackage.dz0;
import defpackage.e62;
import defpackage.ez0;
import defpackage.f01;
import defpackage.fz0;
import defpackage.g01;
import defpackage.gz0;
import defpackage.h01;
import defpackage.i01;
import defpackage.j01;
import defpackage.k01;
import defpackage.mz0;
import defpackage.nz0;
import defpackage.oz0;
import defpackage.py0;
import defpackage.pz0;
import defpackage.qj0;
import defpackage.qy0;
import defpackage.qz0;
import defpackage.ry0;
import defpackage.rz0;
import defpackage.sy0;
import defpackage.sz0;
import defpackage.ty0;
import defpackage.uy0;
import defpackage.vy0;
import defpackage.wy0;
import defpackage.wz0;
import defpackage.xz0;
import defpackage.yy0;
import defpackage.zy0;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.IndicatorInfo;
import net.metaquotes.metatrader4.ui.indicators.IndicatorParamsFragment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class IndicatorParamsFragment extends b implements View.OnClickListener {
    private int J0;
    private int K0;
    private d01 L0;
    private IndicatorInfo M0;
    e62 N0;

    public IndicatorParamsFragment() {
        super(2);
        this.J0 = -1;
        this.K0 = -1;
    }

    private void I2() {
        int i;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        this.L0.i();
        int i2 = this.J0;
        if (i2 != -1 && (i = this.K0) != -1) {
            r0.historyIndicatorUpdate(i2, i, this.M0);
        } else if (!r0.historyIndicatorUpdate(this.M0)) {
            r0.historyIndicatorDelete();
        } else {
            qj0.c(new wz0(L()).l());
            r0.historyIndicatorAdd(false);
        }
    }

    private d01.c J2(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        FragmentActivity H = H();
        if ("Moving Average".equals(str)) {
            return new oz0(H);
        }
        if ("Bollinger Bands".equals(str)) {
            return new vy0(H);
        }
        if ("Average Directional Movement Index".equals(str)) {
            return new ry0(H);
        }
        if ("Envelopes".equals(str)) {
            return new cz0(H);
        }
        if ("Standard Deviation".equals(str)) {
            return new j01(H);
        }
        if ("Ichimoku Kinko Hyo".equals(str)) {
            return new gz0(H);
        }
        if ("Average True Range".equals(str)) {
            return new ty0(H);
        }
        if ("Bears Power".equals(str)) {
            return new yy0(H);
        }
        if ("Bulls Power".equals(str)) {
            return new zy0(H);
        }
        if ("Commodity Channel Index".equals(str)) {
            return new az0(H);
        }
        if ("DeMarker".equals(str)) {
            return new bz0(H);
        }
        if ("Force Index".equals(str)) {
            return new dz0(H);
        }
        if ("Momentum".equals(str)) {
            return new qz0(H);
        }
        if ("Moving Average of Oscillator".equals(str)) {
            return new sz0(H);
        }
        if ("Relative Strength Index".equals(str)) {
            return new f01(H);
        }
        if ("Relative Vigor Index".equals(str)) {
            return new g01(H);
        }
        if ("Williams' Percent Range".equals(str)) {
            return new xz0(H);
        }
        if ("Accumulation/Distribution".equals(str)) {
            return new py0(H);
        }
        if ("Money Flow Index".equals(str)) {
            return new pz0(H);
        }
        if ("On Balance Volume".equals(str)) {
            return new rz0(H);
        }
        if ("Volumes".equals(str)) {
            return new k01(H);
        }
        if ("Accelerator Oscillator".equals(str)) {
            return new qy0(H);
        }
        if ("Awesome Oscillator".equals(str)) {
            return new sy0(H);
        }
        if ("Gator Oscillator".equals(str)) {
            return new fz0(H);
        }
        if ("Alligator".equals(str)) {
            return new uy0(H);
        }
        if ("Market Facilitation Index".equals(str)) {
            return new wy0(H);
        }
        if ("Parabolic SAR".equals(str)) {
            return new h01(H);
        }
        if ("Fractals".equals(str)) {
            return new ez0(H);
        }
        if ("MACD".equals(str)) {
            return new nz0(H);
        }
        if ("Stochastic Oscillator".equals(str)) {
            return new i01(H);
        }
        return null;
    }

    private void K2() {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        final ListView listView = (ListView) s0.findViewById(R.id.params_list);
        for (int i = 0; i < this.L0.getCount(); i++) {
            listView.addHeaderView(this.L0.getView(i, null, null));
        }
        listView.setAdapter((ListAdapter) new ArrayAdapter(H(), android.R.layout.simple_list_item_1));
        Button button = (Button) s0.findViewById(R.id.reset);
        if (button != null) {
            button.setOnClickListener(this);
        }
        new Handler().postDelayed(new Runnable() { // from class: uz0
            @Override // java.lang.Runnable
            public final void run() {
                listView.invalidateViews();
            }
        }, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L2(IndicatorInfo indicatorInfo) {
        wz0 wz0Var = new wz0(L());
        NavHostFragment.o2(this).K(R.id.nav_indicator_levels, new mz0(wz0Var.l(), wz0Var.m(), indicatorInfo).b());
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_indicator_params, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.menu_done) {
            if (this.L0 != null) {
                I2();
            }
            NavHostFragment.o2(this).R(R.id.nav_chart_windows, false);
        }
        return super.c1(menuItem);
    }

    @Override // androidx.fragment.app.Fragment
    public void k1(Bundle bundle) {
        super.k1(bundle);
        bundle.putSerializable("STATE_INDICATOR_INFO", this.M0);
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        A2(o0(R.string.params) + ": " + new wz0(L()).l());
        C2();
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        d01 d01Var = this.L0;
        if (d01Var != null) {
            d01Var.i();
        }
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        view.setSaveEnabled(false);
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        wz0 wz0Var = new wz0(L());
        this.J0 = wz0Var.m();
        this.K0 = wz0Var.k();
        d01.c J2 = J2(wz0Var.l());
        if (bundle == null || !bundle.containsKey("STATE_INDICATOR_INFO")) {
            Bundle L = L();
            if (!(L != null ? L.getBoolean("modified", false) : false)) {
                if (L != null) {
                    L.putBoolean("modified", true);
                }
                if (this.J0 == -1 || this.K0 == -1) {
                    IndicatorInfo indicatorInfo = new IndicatorInfo();
                    if (r0.historyIndicatorInfo(indicatorInfo)) {
                        this.M0 = indicatorInfo;
                    }
                } else {
                    IndicatorInfo indicatorInfo2 = new IndicatorInfo();
                    if (r0.historyIndicatorInfo(this.J0, this.K0, indicatorInfo2)) {
                        this.M0 = indicatorInfo2;
                    }
                }
            }
        } else {
            this.M0 = (IndicatorInfo) bundle.get("STATE_INDICATOR_INFO");
        }
        if (this.M0 == null || J2 == null) {
            this.N0.g(this);
            return;
        }
        d01 d01Var = new d01(R1(), this.M0, J2, M());
        this.L0 = d01Var;
        d01Var.x(new d01.d() { // from class: tz0
            @Override // d01.d
            public final void a(IndicatorInfo indicatorInfo3) {
                IndicatorParamsFragment.this.L2(indicatorInfo3);
            }
        });
        K2();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        net.metaquotes.metatrader4.terminal.a r0;
        int i;
        if (view.getId() != R.id.reset || (r0 = net.metaquotes.metatrader4.terminal.a.r0()) == null || L() == null) {
            return;
        }
        int i2 = this.J0;
        if (i2 == -1 || (i = this.K0) == -1) {
            if (r0.historyIndicatorSettingsDefault() && r0.historyIndicatorInfo(this.M0)) {
                this.L0.w();
                return;
            }
            return;
        }
        if (r0.historyIndicatorSettingsDefault(i2, i) && r0.historyIndicatorInfo(this.J0, this.K0, this.M0)) {
            this.L0.w();
        }
    }

    @Override // defpackage.jc
    public void w2(Menu menu, MenuInflater menuInflater) {
        MenuItem add = menu.add(0, R.id.menu_done, 0, R.string.button_done);
        if (add != null) {
            add.setShowAsAction(6);
        }
    }
}
