package net.metaquotes.metatrader4.ui.settings;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.jc;
import defpackage.w10;
import defpackage.y10;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.common.ui.MetaTraderSpinner;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.ChartColorInfo;
import net.metaquotes.metatrader4.ui.indicators.view.ColorsPallet;
import net.metaquotes.metatrader4.ui.indicators.view.LineStyleView;
import net.metaquotes.metatrader4.ui.settings.ChartSettingsFragment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChartSettingsFragment extends jc {
    private net.metaquotes.metatrader4.terminal.a G0;
    private ChartColorInfo H0;
    private y10 I0;
    private MetaTraderSpinner J0;
    private f K0;
    private boolean L0 = false;
    private final d M0 = new a(this);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends d {
        a(Fragment fragment) {
            super(fragment);
        }

        private void d(ChartColorInfo chartColorInfo, int i, int i2) {
            switch (i) {
                case 0:
                    chartColorInfo.background = i2;
                    break;
                case 1:
                    chartColorInfo.foreground = i2;
                    break;
                case 2:
                    chartColorInfo.grid = i2;
                    break;
                case 3:
                    chartColorInfo.chartUp = i2;
                    break;
                case 4:
                    chartColorInfo.chartDown = i2;
                    break;
                case 5:
                    chartColorInfo.bullCandle = i2;
                    break;
                case 6:
                    chartColorInfo.bearCandle = i2;
                    break;
                case 7:
                    chartColorInfo.chartLine = i2;
                    break;
                case 8:
                    chartColorInfo.volume = i2;
                    break;
                case 9:
                    chartColorInfo.bid = i2;
                    break;
                case 10:
                    chartColorInfo.ask = i2;
                    break;
                case 12:
                    chartColorInfo.stopLevel = i2;
                    break;
            }
        }

        @Override // net.metaquotes.metatrader4.ui.settings.ChartSettingsFragment.d
        public void c(int i, int i2) {
            ChartSettingsFragment.this.H0.type = 3;
            d(ChartSettingsFragment.this.H0, i, i2);
            ChartSettingsFragment.this.L0 = true;
            ChartSettingsFragment.this.J0.setSelection(g.d(ChartSettingsFragment.this.H0.type).ordinal());
            f fVar = ChartSettingsFragment.this.K0;
            ChartSettingsFragment chartSettingsFragment = ChartSettingsFragment.this;
            fVar.a(chartSettingsFragment.S2(chartSettingsFragment.H0));
            ChartSettingsFragment.this.K0.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends e {
        b() {
            super();
        }

        private void b(int i) {
            boolean a = y10.a(ChartSettingsFragment.this.q2());
            int e = g.e(i);
            if (e != 3) {
                ChartSettingsFragment chartSettingsFragment = ChartSettingsFragment.this;
                chartSettingsFragment.H0 = chartSettingsFragment.G0.historyChartGetDefaultColors(e, a);
            } else if (!ChartSettingsFragment.this.I0.b(ChartSettingsFragment.this.H0)) {
                ChartSettingsFragment chartSettingsFragment2 = ChartSettingsFragment.this;
                chartSettingsFragment2.H0 = chartSettingsFragment2.G0.historyChartGetCurrentColors();
                ChartSettingsFragment.this.H0.type = 3;
            }
            f fVar = ChartSettingsFragment.this.K0;
            ChartSettingsFragment chartSettingsFragment3 = ChartSettingsFragment.this;
            fVar.a(chartSettingsFragment3.S2(chartSettingsFragment3.H0));
            ChartSettingsFragment.this.K0.notifyDataSetChanged();
        }

        @Override // net.metaquotes.metatrader4.ui.settings.ChartSettingsFragment.e
        void a(int i) {
            if (ChartSettingsFragment.this.L0) {
                ChartSettingsFragment.this.L0 = false;
            } else {
                b(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class c {
        int a;
        int b;
        int c;

        c(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static abstract class d implements AdapterView.OnItemClickListener {
        private final Fragment m;

        d(Fragment fragment) {
            this.m = fragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(c cVar, w10 w10Var, int i) {
            c(cVar.a, i);
            w10Var.n2();
        }

        public abstract void c(int i, int i2);

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            final c cVar = (c) adapterView.getItemAtPosition(i);
            final w10 w10Var = new w10();
            w10Var.C2(cVar.b);
            w10Var.B2(this.m.M(), "");
            w10Var.D2(new ColorsPallet.a() { // from class: net.metaquotes.metatrader4.ui.settings.a
                @Override // net.metaquotes.metatrader4.ui.indicators.view.ColorsPallet.a
                public final void a(int i2) {
                    ChartSettingsFragment.d.this.b(cVar, w10Var, i2);
                }
            });
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static abstract class e implements AdapterView.OnItemSelectedListener {
        abstract void a(int i);

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
            a(i);
        }

        private e() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class f extends BaseAdapter {
        private final LayoutInflater m;
        private final List n = new ArrayList();

        f(Context context) {
            this.m = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        public void a(List list) {
            this.n.clear();
            this.n.addAll(list);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.n.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.n.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return ((c) this.n.get(i)).a;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = this.m.inflate(R.layout.record_param_chart, viewGroup, false);
            }
            LineStyleView lineStyleView = (LineStyleView) view.findViewById(R.id.param_line);
            TextView textView = (TextView) view.findViewById(R.id.title);
            c cVar = (c) this.n.get(i);
            lineStyleView.setColor(cVar.b);
            textView.setText(cVar.c);
            return view;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private enum g {
        COLOR_ON_WHITE,
        GREEN_ON_BLACK,
        BLACK_ON_WHITE,
        CUSTOM;

        static int c(g gVar) {
            int ordinal = gVar.ordinal();
            return ordinal != 0 ? ordinal != 1 ? ordinal != 2 ? R.string.chart_color_scheme_custom : R.string.chart_color_scheme_white : R.string.chart_color_scheme_black : R.string.chart_color_scheme_light;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static g d(int i) {
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? CUSTOM : COLOR_ON_WHITE : CUSTOM : BLACK_ON_WHITE : GREEN_ON_BLACK;
        }

        static int e(int i) {
            int ordinal = g(i).ordinal();
            if (ordinal == 0) {
                return 4;
            }
            int i2 = 1;
            if (ordinal != 1) {
                i2 = 2;
                if (ordinal != 2) {
                    return 3;
                }
            }
            return i2;
        }

        static String[] f(Context context) {
            g[] values = values();
            String[] strArr = new String[values.length];
            for (int i = 0; i < values.length; i++) {
                strArr[i] = context.getString(c(values[i]));
            }
            return strArr;
        }

        static g g(int i) {
            g[] values = values();
            return (i < 0 || i >= values.length) ? CUSTOM : values[i];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List S2(ChartColorInfo chartColorInfo) {
        ArrayList arrayList = new ArrayList();
        if (chartColorInfo.type == 3) {
            arrayList.add(new c(0, chartColorInfo.background, R.string.chart_color_background));
        }
        arrayList.add(new c(1, chartColorInfo.foreground, R.string.chart_color_foreground));
        arrayList.add(new c(2, chartColorInfo.grid, R.string.chart_color_grid));
        arrayList.add(new c(3, chartColorInfo.chartUp, R.string.chart_color_bar_up));
        arrayList.add(new c(4, chartColorInfo.chartDown, R.string.chart_color_bar_down));
        arrayList.add(new c(5, chartColorInfo.bullCandle, R.string.chart_color_bull_candle));
        arrayList.add(new c(6, chartColorInfo.bearCandle, R.string.chart_color_bear_candle));
        arrayList.add(new c(7, chartColorInfo.chartLine, R.string.chart_color_chart_line));
        arrayList.add(new c(8, chartColorInfo.volume, R.string.chart_color_volume));
        arrayList.add(new c(9, chartColorInfo.bid, R.string.chart_color_bid));
        arrayList.add(new c(10, chartColorInfo.ask, R.string.chart_color_ask));
        arrayList.add(new c(11, chartColorInfo.last, R.string.chart_color_last));
        arrayList.add(new c(12, chartColorInfo.stopLevel, R.string.chart_color_stop_levels));
        return arrayList;
    }

    public void R2() {
        ChartColorInfo chartColorInfo = this.H0;
        if (chartColorInfo.type == 3) {
            this.I0.d(chartColorInfo);
        }
        this.G0.historyChartColorScheme(this.H0, y10.a(q2()));
        this.G0.b(3002);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_chart_settings, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.menu_done) {
            R2();
            NavHostFragment.o2(this).P();
        }
        return super.c1(menuItem);
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        z2(R.string.chart_color_settings);
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        this.G0 = r0;
        if (r0 == null) {
            return;
        }
        Context context = view.getContext();
        ListView listView = (ListView) view.findViewById(R.id.settings_list);
        this.I0 = new y10(context);
        this.H0 = this.G0.historyChartGetCurrentColors();
        f fVar = new f(context);
        this.K0 = fVar;
        fVar.a(S2(this.H0));
        listView.setAdapter((ListAdapter) this.K0);
        listView.setOnItemClickListener(this.M0);
        MetaTraderSpinner.a aVar = new MetaTraderSpinner.a(context, R.layout.record_param_spinner, R.id.param_title);
        aVar.setDropDownViewResource(R.layout.record_param_spinner_dropdown);
        aVar.a(R.string.chart_color_scheme);
        aVar.addAll(g.f(context));
        MetaTraderSpinner metaTraderSpinner = (MetaTraderSpinner) view.findViewById(R.id.scheme_type);
        this.J0 = metaTraderSpinner;
        metaTraderSpinner.setAdapter((SpinnerAdapter) aVar);
        this.J0.setOnItemSelectedListener(new b());
        this.J0.setSelectionInternal(g.d(this.H0.type).ordinal());
    }

    @Override // defpackage.jc
    public void w2(Menu menu, MenuInflater menuInflater) {
        MenuItem add = menu.add(0, R.id.menu_done, 0, R.string.button_done);
        if (add != null) {
            add.setShowAsAction(6);
        }
    }
}
