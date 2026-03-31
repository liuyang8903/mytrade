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
import defpackage.a31;
import defpackage.a41;
import defpackage.b31;
import defpackage.b41;
import defpackage.c31;
import defpackage.d31;
import defpackage.dm0;
import defpackage.e31;
import defpackage.f31;
import defpackage.f41;
import defpackage.g41;
import defpackage.h31;
import defpackage.i31;
import defpackage.j31;
import defpackage.jg2;
import defpackage.k31;
import defpackage.l31;
import defpackage.m31;
import defpackage.m41;
import defpackage.n31;
import defpackage.o31;
import defpackage.o41;
import defpackage.p31;
import defpackage.p41;
import defpackage.q41;
import defpackage.r41;
import defpackage.s41;
import defpackage.t41;
import defpackage.v31;
import defpackage.w31;
import defpackage.x31;
import defpackage.y21;
import defpackage.y31;
import defpackage.z21;
import defpackage.z31;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.IndicatorInfo;
import net.metaquotes.metatrader4.ui.indicators.IndicatorParamsFragment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class IndicatorParamsFragment extends b implements View.OnClickListener {
    private int J0;
    private int K0;
    private m41 L0;
    private IndicatorInfo M0;
    jg2 N0;

    public IndicatorParamsFragment() {
        super(2);
        this.J0 = -1;
        this.K0 = -1;
    }

    private void J2() {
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
            dm0.c(new f41(L()).l());
            r0.historyIndicatorAdd(false);
        }
    }

    private m41.c K2(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        FragmentActivity H = H();
        if ("Moving Average".equals(str)) {
            return new x31(H);
        }
        if ("Bollinger Bands".equals(str)) {
            return new e31(H);
        }
        if ("Average Directional Movement Index".equals(str)) {
            return new a31(H);
        }
        if ("Envelopes".equals(str)) {
            return new l31(H);
        }
        if ("Standard Deviation".equals(str)) {
            return new s41(H);
        }
        if ("Ichimoku Kinko Hyo".equals(str)) {
            return new p31(H);
        }
        if ("Average True Range".equals(str)) {
            return new c31(H);
        }
        if ("Bears Power".equals(str)) {
            return new h31(H);
        }
        if ("Bulls Power".equals(str)) {
            return new i31(H);
        }
        if ("Commodity Channel Index".equals(str)) {
            return new j31(H);
        }
        if ("DeMarker".equals(str)) {
            return new k31(H);
        }
        if ("Force Index".equals(str)) {
            return new m31(H);
        }
        if ("Momentum".equals(str)) {
            return new z31(H);
        }
        if ("Moving Average of Oscillator".equals(str)) {
            return new b41(H);
        }
        if ("Relative Strength Index".equals(str)) {
            return new o41(H);
        }
        if ("Relative Vigor Index".equals(str)) {
            return new p41(H);
        }
        if ("Williams' Percent Range".equals(str)) {
            return new g41(H);
        }
        if ("Accumulation/Distribution".equals(str)) {
            return new y21(H);
        }
        if ("Money Flow Index".equals(str)) {
            return new y31(H);
        }
        if ("On Balance Volume".equals(str)) {
            return new a41(H);
        }
        if ("Volumes".equals(str)) {
            return new t41(H);
        }
        if ("Accelerator Oscillator".equals(str)) {
            return new z21(H);
        }
        if ("Awesome Oscillator".equals(str)) {
            return new b31(H);
        }
        if ("Gator Oscillator".equals(str)) {
            return new o31(H);
        }
        if ("Alligator".equals(str)) {
            return new d31(H);
        }
        if ("Market Facilitation Index".equals(str)) {
            return new f31(H);
        }
        if ("Parabolic SAR".equals(str)) {
            return new q41(H);
        }
        if ("Fractals".equals(str)) {
            return new n31(H);
        }
        if ("MACD".equals(str)) {
            return new w31(H);
        }
        if ("Stochastic Oscillator".equals(str)) {
            return new r41(H);
        }
        return null;
    }

    private void L2() {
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
        new Handler().postDelayed(new Runnable() { // from class: d41
            @Override // java.lang.Runnable
            public final void run() {
                listView.invalidateViews();
            }
        }, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M2(IndicatorInfo indicatorInfo) {
        f41 f41Var = new f41(L());
        NavHostFragment.o2(this).K(R.id.nav_indicator_levels, new v31(f41Var.l(), f41Var.m(), indicatorInfo).b());
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_indicator_params, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.menu_done) {
            if (this.L0 != null) {
                J2();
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

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        B2(o0(R.string.params) + ": " + new f41(L()).l());
        D2();
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        m41 m41Var = this.L0;
        if (m41Var != null) {
            m41Var.i();
        }
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        view.setSaveEnabled(false);
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        f41 f41Var = new f41(L());
        this.J0 = f41Var.m();
        this.K0 = f41Var.k();
        m41.c K2 = K2(f41Var.l());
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
        if (this.M0 == null || K2 == null) {
            this.N0.g(this);
            return;
        }
        m41 m41Var = new m41(R1(), this.M0, K2, M());
        this.L0 = m41Var;
        m41Var.x(new m41.d() { // from class: c41
            @Override // m41.d
            public final void a(IndicatorInfo indicatorInfo3) {
                IndicatorParamsFragment.this.M2(indicatorInfo3);
            }
        });
        L2();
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

    @Override // defpackage.oc
    public void x2(Menu menu, MenuInflater menuInflater) {
        MenuItem add = menu.add(0, R.id.menu_done, 0, R.string.button_done);
        if (add != null) {
            add.setShowAsAction(6);
        }
    }
}
