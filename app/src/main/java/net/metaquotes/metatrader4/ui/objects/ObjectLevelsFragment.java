package net.metaquotes.metatrader4.ui.objects;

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
import defpackage.e62;
import defpackage.lp1;
import defpackage.sy1;
import defpackage.v10;
import defpackage.w10;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.common.ui.MetaTraderSpinner;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.Publisher;
import net.metaquotes.metatrader4.types.ObjectInfo;
import net.metaquotes.metatrader4.ui.indicators.view.ColorsPallet;
import net.metaquotes.metatrader4.ui.indicators.view.LineStyleView;
import net.metaquotes.metatrader4.ui.objects.ObjectLevelsFragment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ObjectLevelsFragment extends net.metaquotes.metatrader4.ui.objects.c implements View.OnClickListener {
    private ObjectInfo N0;
    private int O0;
    private int P0;
    private int Q0;
    e62 R0;
    private final sy1 S0;
    private ViewGroup T0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements sy1 {
        a() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            if (obj == null || ObjectLevelsFragment.this.N0 == null || !obj.equals(ObjectLevelsFragment.this.N0.name)) {
                return;
            }
            ObjectLevelsFragment objectLevelsFragment = ObjectLevelsFragment.this;
            objectLevelsFragment.R0.c(objectLevelsFragment);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
            if (ObjectLevelsFragment.this.N0.levels != null) {
                for (int i2 = 0; i2 < ObjectLevelsFragment.this.N0.levels.size(); i2++) {
                    ObjectInfo.Level level = ObjectLevelsFragment.this.N0.levels.get(i2);
                    if (level != null) {
                        level.width = i + 1;
                    }
                }
            }
            ObjectLevelsFragment.this.P0 = i + 1;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
            if (ObjectLevelsFragment.this.N0.levels != null) {
                for (int i = 0; i < ObjectLevelsFragment.this.N0.levels.size(); i++) {
                    ObjectInfo.Level level = ObjectLevelsFragment.this.N0.levels.get(i);
                    if (level != null) {
                        level.width = 1;
                    }
                }
            }
            ObjectLevelsFragment.this.P0 = 1;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class e implements InputFilter {
        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            while (i < i2) {
                if (" $#%()+,-./0123456789:ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz°".indexOf(charSequence.charAt(i)) == -1) {
                    return "";
                }
                i++;
            }
            return charSequence;
        }

        private e() {
        }
    }

    public ObjectLevelsFragment() {
        super(2);
        this.O0 = -15954433;
        this.P0 = 1;
        this.Q0 = 1;
        this.S0 = new a();
    }

    private View U2(ViewGroup viewGroup) {
        ObjectInfo objectDefaultGet;
        List<ObjectInfo.Level> list;
        ObjectInfo.Level level;
        int i;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        LayoutInflater layoutInflater = (LayoutInflater) R1().getSystemService("layout_inflater");
        if (layoutInflater == null || this.N0 == null) {
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.param_line, viewGroup, false);
        final LineStyleView lineStyleView = (LineStyleView) inflate.findViewById(R.id.param_line);
        MetaTraderSpinner metaTraderSpinner = (MetaTraderSpinner) inflate.findViewById(R.id.param_value);
        if (lineStyleView != null && metaTraderSpinner != null) {
            if (this.N0.levels != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= this.N0.levels.size()) {
                        break;
                    }
                    ObjectInfo.Level level2 = this.N0.levels.get(i2);
                    if (level2 != null) {
                        this.O0 = level2.color;
                        this.P0 = level2.width;
                        this.Q0 = level2.style;
                        break;
                    }
                    i2++;
                }
            }
            List<ObjectInfo.Level> list2 = this.N0.levels;
            if ((list2 == null || list2.size() == 0) && r0 != null && (objectDefaultGet = r0.objectDefaultGet(this.N0.name)) != null && (list = objectDefaultGet.levels) != null && list.size() > 0 && (level = objectDefaultGet.levels.get(0)) != null) {
                this.O0 = level.color;
                this.P0 = level.width;
                this.Q0 = level.style;
            }
            lineStyleView.setColor(this.O0);
            lineStyleView.setOnClickListener(new View.OnClickListener() { // from class: gp1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ObjectLevelsFragment.this.X2(lineStyleView, view);
                }
            });
            MetaTraderSpinner.a Y2 = ObjectInfoFragment.Y2(H());
            Y2.a(R.string.objects_style);
            metaTraderSpinner.setAdapter((SpinnerAdapter) Y2);
            if (this.N0.levels != null) {
                for (int i3 = 0; i3 < this.N0.levels.size(); i3++) {
                    ObjectInfo.Level level3 = this.N0.levels.get(i3);
                    if (level3 != null && ((i = level3.width) < 1 || i > Y2.getCount())) {
                        level3.width = 1;
                    }
                }
            }
            metaTraderSpinner.setSelection(this.P0 - 1);
            metaTraderSpinner.setOnItemSelectedListener(new b());
        }
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W2(LineStyleView lineStyleView, w10 w10Var, int i) {
        ObjectInfo objectInfo = this.N0;
        if (objectInfo == null || objectInfo.levels == null) {
            return;
        }
        for (int i2 = 0; i2 < this.N0.levels.size(); i2++) {
            ObjectInfo.Level level = this.N0.levels.get(i2);
            if (level != null) {
                level.color = i;
            }
        }
        this.O0 = i;
        lineStyleView.setColor(i);
        w10Var.n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X2(final LineStyleView lineStyleView, View view) {
        final w10 w10Var = new w10();
        w10Var.C2(this.O0);
        w10Var.B2(M(), "");
        w10Var.D2(new ColorsPallet.a() { // from class: ip1
            @Override // net.metaquotes.metatrader4.ui.indicators.view.ColorsPallet.a
            public final void a(int i) {
                ObjectLevelsFragment.this.W2(lineStyleView, w10Var, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y2(int i, CompoundButton compoundButton, boolean z) {
        K2(i);
    }

    private void Z2() {
        List<ObjectInfo.Level> list;
        ViewGroup viewGroup = this.T0;
        if (viewGroup == null || this.N0 == null) {
            return;
        }
        viewGroup.removeAllViews();
        ObjectInfo objectInfo = this.N0;
        int size = (objectInfo == null || (list = objectInfo.levels) == null) ? 0 : list.size();
        for (int i = 0; i < size; i++) {
            View V2 = V2(i, this.T0);
            if (V2 != null) {
                this.T0.addView(V2, new TableLayout.LayoutParams(-1, -2));
            }
        }
        View U2 = U2(this.T0);
        if (U2 != null) {
            this.T0.addView(U2, new TableLayout.LayoutParams(-1, -2));
        }
    }

    @Override // defpackage.nc
    protected void H2() {
        List<ObjectInfo.Level> list;
        ObjectInfo objectInfo = this.N0;
        if (objectInfo == null || (list = objectInfo.levels) == null) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            if (this.G0.contains(Long.valueOf(size))) {
                this.N0.levels.remove(size);
            }
        }
        this.G0.clear();
        Z2();
    }

    @Override // defpackage.nc
    protected boolean J2() {
        List<ObjectInfo.Level> list;
        ObjectInfo objectInfo = this.N0;
        return ((objectInfo == null || (list = objectInfo.levels) == null) ? 0 : list.size()) == this.G0.size();
    }

    @Override // defpackage.nc
    protected void L2() {
        if (this.G0 == null) {
            return;
        }
        if (J2()) {
            this.G0.clear();
        } else {
            for (int size = this.N0.levels.size() - 1; size >= 0; size--) {
                this.G0.add(Long.valueOf(size));
            }
        }
        Z2();
    }

    @Override // defpackage.nc
    protected boolean N2(boolean z) {
        if (!super.N2(z)) {
            return false;
        }
        this.G0.clear();
        Z2();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_objects, viewGroup, false);
    }

    public View V2(final int i, ViewGroup viewGroup) {
        List<ObjectInfo.Level> list;
        ObjectInfo.Level level;
        View inflate = ((LayoutInflater) R1().getSystemService("layout_inflater")).inflate(R.layout.record_object_level_edit, viewGroup, false);
        ObjectInfo objectInfo = this.N0;
        if (objectInfo != null && (list = objectInfo.levels) != null && i < list.size() && (level = this.N0.levels.get(i)) != null) {
            EditText editText = (EditText) inflate.findViewById(R.id.level);
            EditText editText2 = (EditText) inflate.findViewById(R.id.description);
            if (editText != null) {
                editText.setText(String.valueOf(level.level));
                editText.addTextChangedListener(new c(level));
            }
            if (editText2 != null) {
                editText2.setFilters(new InputFilter[]{new InputFilter.LengthFilter(31), new e()});
                editText2.setText(level.name);
                editText2.addTextChangedListener(new d(level));
            }
            CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.check);
            if (checkBox != null) {
                if (I2()) {
                    checkBox.setVisibility(0);
                    checkBox.setOnCheckedChangeListener(null);
                    checkBox.setChecked(this.G0.contains(Long.valueOf(i)));
                    checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: hp1
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                            ObjectLevelsFragment.this.Y2(i, compoundButton, z);
                        }
                    });
                    return inflate;
                }
                checkBox.setVisibility(8);
            }
        }
        return inflate;
    }

    @Override // defpackage.nc, androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        if (menuItem == null || menuItem.getItemId() != R.id.menu_add_level) {
            return super.c1(menuItem);
        }
        ObjectInfo objectInfo = this.N0;
        if (objectInfo != null) {
            if (objectInfo.levels == null) {
                objectInfo.levels = new ArrayList();
            }
            this.N0.levels.add(new ObjectInfo.Level("", 0.0d, this.O0, this.P0, this.Q0));
        }
        u2();
        Z2();
        return true;
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        Publisher.subscribe(7000, this.S0);
        Z2();
        ObjectInfo objectInfo = this.N0;
        if (objectInfo != null) {
            A2(objectInfo.name);
        }
        C2();
        try {
            Q1().getWindow().setSoftInputMode(32);
        } catch (NullPointerException unused) {
        }
    }

    @Override // defpackage.nc, androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        Publisher.unsubscribe(7000, this.S0);
    }

    @Override // defpackage.nc, defpackage.jc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.N0 = new lp1(L()).k();
        this.T0 = (ViewGroup) view.findViewById(R.id.levels);
        View findViewById = view.findViewById(R.id.tab_levels);
        if (findViewById != null) {
            findViewById.setVisibility(0);
        }
        View findViewById2 = view.findViewById(R.id.properties_container);
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
        View findViewById3 = view.findViewById(R.id.reset);
        if (findViewById3 != null) {
            findViewById3.setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        net.metaquotes.metatrader4.terminal.a r0;
        ObjectInfo objectInfo;
        ObjectInfo objectDefaultGet;
        if (view.getId() != R.id.reset || (r0 = net.metaquotes.metatrader4.terminal.a.r0()) == null || (objectInfo = this.N0) == null || (objectDefaultGet = r0.objectDefaultGet(objectInfo.name)) == null) {
            return;
        }
        this.N0.levels = objectDefaultGet.levels;
        Z2();
    }

    @Override // defpackage.nc, defpackage.jc
    public void w2(Menu menu, MenuInflater menuInflater) {
        List<ObjectInfo.Level> list;
        boolean z = false;
        MenuItem add = menu.add(0, R.id.menu_add_level, 0, R.string.menu_add);
        if (add != null) {
            add.setShowAsAction(2);
            add.setIcon(new v10(R1()).c(R.drawable.ic_menu_add));
            ObjectInfo objectInfo = this.N0;
            if (objectInfo != null && ((list = objectInfo.levels) == null || list.size() < 32)) {
                z = true;
            }
            add.setEnabled(z);
            super.w2(menu, menuInflater);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements TextWatcher {
        final /* synthetic */ ObjectInfo.Level m;

        c(ObjectInfo.Level level) {
            this.m = level;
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
    class d implements TextWatcher {
        final /* synthetic */ ObjectInfo.Level m;

        d(ObjectInfo.Level level) {
            this.m = level;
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
