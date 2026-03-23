package net.metaquotes.metatrader4.ui.indicators;

import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.SpinnerAdapter;
import android.widget.TableLayout;
import defpackage.d01;
import defpackage.e62;
import defpackage.mz0;
import defpackage.u10;
import defpackage.w10;
import defpackage.yn2;
import java.util.List;
import net.metaquotes.common.ui.MetaTraderSpinner;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.IndicatorInfo;
import net.metaquotes.metatrader4.ui.indicators.IndicatorLevelsFragment;
import net.metaquotes.metatrader4.ui.indicators.view.ColorsPallet;
import net.metaquotes.metatrader4.ui.indicators.view.LineStyleView;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class IndicatorLevelsFragment extends net.metaquotes.metatrader4.ui.indicators.a implements View.OnClickListener {
    private ViewGroup N0;
    private IndicatorInfo O0;
    private int P0;
    private int Q0;
    private int R0;
    e62 S0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements AdapterView.OnItemSelectedListener {
        c() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
            for (int i2 = 0; i2 < IndicatorLevelsFragment.this.O0.levels.size(); i2++) {
                IndicatorInfo.LevelInfo levelInfo = IndicatorLevelsFragment.this.O0.levels.get(i2);
                if (levelInfo != null) {
                    levelInfo.width = i + 1;
                }
            }
            IndicatorLevelsFragment.this.Q0 = i + 1;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
            for (int i = 0; i < IndicatorLevelsFragment.this.O0.levels.size(); i++) {
                IndicatorInfo.LevelInfo levelInfo = IndicatorLevelsFragment.this.O0.levels.get(i);
                if (levelInfo != null) {
                    levelInfo.width = 1;
                }
            }
            IndicatorLevelsFragment.this.Q0 = 1;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class d implements InputFilter {
        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            while (i < i2) {
                char charAt = charSequence.charAt(i);
                if ((charAt < 'A' || charAt > 'Z') && ((charAt < 'a' || charAt > 'z') && !((charAt >= '0' && charAt <= '9') || charAt == ' ' || charAt == '_' || charAt == '.' || charAt == '%' || charAt == '$'))) {
                    return "";
                }
                i++;
            }
            return charSequence;
        }

        private d() {
        }
    }

    public IndicatorLevelsFragment() {
        super(2);
        this.P0 = -4144960;
        this.Q0 = 1;
        this.R0 = 1;
    }

    private View U2(ViewGroup viewGroup) {
        int i;
        LayoutInflater layoutInflater = (LayoutInflater) R1().getSystemService("layout_inflater");
        if (layoutInflater == null || this.O0 == null) {
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.param_line, viewGroup, false);
        final LineStyleView lineStyleView = (LineStyleView) inflate.findViewById(R.id.param_line);
        MetaTraderSpinner metaTraderSpinner = (MetaTraderSpinner) inflate.findViewById(R.id.param_value);
        if (lineStyleView != null && metaTraderSpinner != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.O0.levels.size()) {
                    break;
                }
                IndicatorInfo.LevelInfo levelInfo = this.O0.levels.get(i2);
                if (levelInfo != null) {
                    this.P0 = levelInfo.color;
                    this.Q0 = levelInfo.width;
                    this.R0 = levelInfo.style;
                    break;
                }
                i2++;
            }
            lineStyleView.setColor(this.P0);
            lineStyleView.setOnClickListener(new View.OnClickListener() { // from class: iz0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    IndicatorLevelsFragment.this.W2(lineStyleView, view);
                }
            });
            MetaTraderSpinner.a k = d01.k(H());
            k.a(R.string.style);
            metaTraderSpinner.setAdapter((SpinnerAdapter) k);
            for (int i3 = 0; i3 < this.O0.levels.size(); i3++) {
                IndicatorInfo.LevelInfo levelInfo2 = this.O0.levels.get(i3);
                if (levelInfo2 != null && ((i = levelInfo2.width) < 1 || i > k.getCount())) {
                    levelInfo2.width = 1;
                }
            }
            int i4 = this.Q0;
            if (i4 > 0 && i4 - 1 < metaTraderSpinner.getAdapter().getCount()) {
                metaTraderSpinner.setSelection(this.Q0 - 1);
            }
            metaTraderSpinner.setOnItemSelectedListener(new c());
        }
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W2(LineStyleView lineStyleView, View view) {
        Z2(lineStyleView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X2(int i, CompoundButton compoundButton, boolean z) {
        K2(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y2(LineStyleView lineStyleView, w10 w10Var, int i) {
        if (this.O0 == null) {
            return;
        }
        for (int i2 = 0; i2 < this.O0.levels.size(); i2++) {
            IndicatorInfo.LevelInfo levelInfo = this.O0.levels.get(i2);
            if (levelInfo != null) {
                levelInfo.color = i;
            }
        }
        this.P0 = i;
        lineStyleView.setColor(i);
        w10Var.n2();
    }

    private void Z2(final LineStyleView lineStyleView) {
        final w10 w10Var = new w10();
        w10Var.C2(this.P0);
        w10Var.B2(M(), "");
        w10Var.D2(new ColorsPallet.a() { // from class: jz0
            @Override // net.metaquotes.metatrader4.ui.indicators.view.ColorsPallet.a
            public final void a(int i) {
                IndicatorLevelsFragment.this.Y2(lineStyleView, w10Var, i);
            }
        });
    }

    private void a3() {
        ViewGroup viewGroup = this.N0;
        if (viewGroup == null || this.O0 == null) {
            return;
        }
        viewGroup.removeAllViews();
        IndicatorInfo indicatorInfo = this.O0;
        int size = indicatorInfo == null ? 0 : indicatorInfo.levels.size();
        for (int i = 0; i < size; i++) {
            View V2 = V2(i, this.N0);
            if (V2 != null) {
                this.N0.addView(V2, new TableLayout.LayoutParams(-1, -2));
            }
        }
        View U2 = U2(this.N0);
        if (U2 != null) {
            this.N0.addView(U2, new TableLayout.LayoutParams(-1, -2));
        }
    }

    @Override // defpackage.nc
    protected void H2() {
        IndicatorInfo indicatorInfo = this.O0;
        if (indicatorInfo == null) {
            return;
        }
        List<IndicatorInfo.LevelInfo> list = indicatorInfo.levels;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (this.G0.contains(Long.valueOf(size))) {
                list.remove(size);
            }
        }
        this.G0.clear();
        a3();
    }

    @Override // defpackage.nc
    protected boolean J2() {
        IndicatorInfo indicatorInfo = this.O0;
        return (indicatorInfo == null ? 0 : indicatorInfo.levels.size()) == this.G0.size();
    }

    @Override // defpackage.nc
    protected void L2() {
        if (this.G0 == null) {
            return;
        }
        if (J2()) {
            this.G0.clear();
        } else {
            for (int size = this.O0.levels.size() - 1; size >= 0; size--) {
                this.G0.add(Long.valueOf(size));
            }
        }
        a3();
    }

    @Override // defpackage.nc
    protected boolean N2(boolean z) {
        if (!super.N2(z)) {
            return false;
        }
        this.G0.clear();
        a3();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_indicator_params, viewGroup, false);
    }

    public View V2(final int i, ViewGroup viewGroup) {
        View inflate = ((LayoutInflater) R1().getSystemService("layout_inflater")).inflate(R.layout.record_indicator_level_edit, viewGroup, false);
        IndicatorInfo.LevelInfo levelInfo = this.O0.levels.get(i);
        if (levelInfo == null) {
            return inflate;
        }
        EditText editText = (EditText) inflate.findViewById(R.id.level);
        EditText editText2 = (EditText) inflate.findViewById(R.id.description);
        if (editText != null) {
            editText.setText(yn2.g(levelInfo.level, 6, true));
            editText.addTextChangedListener(new a(levelInfo));
        }
        if (editText2 != null) {
            editText2.setFilters(new InputFilter[]{new InputFilter.LengthFilter(31), new d()});
            editText2.setText(levelInfo.name);
            editText2.addTextChangedListener(new b(levelInfo));
        }
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.check);
        if (checkBox != null) {
            if (I2()) {
                checkBox.setVisibility(0);
                checkBox.setOnCheckedChangeListener(null);
                checkBox.setChecked(this.G0.contains(Long.valueOf(i)));
                checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: hz0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        IndicatorLevelsFragment.this.X2(i, compoundButton, z);
                    }
                });
                return inflate;
            }
            checkBox.setVisibility(8);
        }
        return inflate;
    }

    @Override // defpackage.nc, androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        if (menuItem == null || menuItem.getItemId() != R.id.menu_add_level) {
            return super.c1(menuItem);
        }
        IndicatorInfo indicatorInfo = this.O0;
        if (indicatorInfo == null) {
            return true;
        }
        indicatorInfo.levels.add(new IndicatorInfo.LevelInfo("", 0.0d, this.P0, this.Q0, 0));
        u2();
        a3();
        return true;
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        A2(o0(R.string.levels) + " " + new mz0(L()).m());
        C2();
        if (this.O0 == null) {
            this.S0.g(this);
            return;
        }
        a3();
        try {
            Q1().getWindow().setSoftInputMode(32);
        } catch (NullPointerException unused) {
        }
    }

    @Override // defpackage.nc, defpackage.jc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.N0 = (ViewGroup) view.findViewById(R.id.levels);
        View findViewById = view.findViewById(R.id.tab_levels);
        if (findViewById != null) {
            findViewById.setVisibility(0);
        }
        View findViewById2 = view.findViewById(R.id.params_list);
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
        View findViewById3 = view.findViewById(R.id.reset);
        if (findViewById3 != null) {
            findViewById3.setOnClickListener(this);
        }
        this.O0 = new mz0(L()).l();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        net.metaquotes.metatrader4.terminal.a r0;
        if (view.getId() == R.id.reset && (r0 = net.metaquotes.metatrader4.terminal.a.r0()) != null) {
            mz0 mz0Var = new mz0(L());
            int n = mz0Var.n();
            int k = mz0Var.k();
            if (n == -1 || k == -1) {
                if (!r0.historyIndicatorLevelsDefault() || !r0.historyIndicatorInfo(this.O0)) {
                    return;
                }
            } else if (!r0.historyIndicatorLevelsDefault(n, k) || !r0.historyIndicatorInfo(n, k, this.O0)) {
                return;
            }
            if (this.O0 == null) {
                return;
            }
            a3();
        }
    }

    @Override // defpackage.nc, defpackage.jc
    public void w2(Menu menu, MenuInflater menuInflater) {
        MenuItem add = menu.add(0, R.id.menu_add_level, 0, R.string.menu_add);
        if (add != null) {
            add.setShowAsAction(2);
            add.setIcon(new u10(R1()).d(R.drawable.ic_menu_add));
            IndicatorInfo indicatorInfo = this.O0;
            if (indicatorInfo != null) {
                add.setEnabled(indicatorInfo.levels.size() < 32);
            }
            super.w2(menu, menuInflater);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements TextWatcher {
        final /* synthetic */ IndicatorInfo.LevelInfo m;

        a(IndicatorInfo.LevelInfo levelInfo) {
            this.m = levelInfo;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable == null) {
                return;
            }
            if (editable.length() == 0) {
                this.m.level = 0.0d;
                return;
            }
            try {
                this.m.level = Double.parseDouble(editable.toString());
            } catch (NumberFormatException unused) {
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements TextWatcher {
        final /* synthetic */ IndicatorInfo.LevelInfo m;

        b(IndicatorInfo.LevelInfo levelInfo) {
            this.m = levelInfo;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            this.m.name = editable == null ? "" : editable.toString();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
