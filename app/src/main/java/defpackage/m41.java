package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;
import net.metaquotes.common.ui.MetaTraderSpinner;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.IndicatorInfo;
import net.metaquotes.metatrader4.ui.indicators.view.ColorsPallet;
import net.metaquotes.metatrader4.ui.indicators.view.LineStyleView;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class m41 extends BaseAdapter {
    private final IndicatorInfo m;
    private final LayoutInflater n;
    private final c o;
    private final BaseAdapter p;
    private final ArrayList q = new ArrayList();
    private final Context r;
    private final FragmentManager s;
    private d t;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class b {
        public final int a;
        public final String b;

        public String toString() {
            return this.b;
        }

        private b(int i, String str) {
            this.a = i;
            this.b = str;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface c {
        int a(int i);

        int b(IndicatorInfo indicatorInfo);

        void c(int i, IndicatorInfo indicatorInfo, IndicatorInfo.GraphInfo graphInfo);

        String d(int i, IndicatorInfo indicatorInfo);

        int e(int i, IndicatorInfo indicatorInfo);

        int f(int i, IndicatorInfo indicatorInfo);

        MetaTraderSpinner.a g(int i);

        int getCount();

        int getType(int i);

        IndicatorInfo.GraphInfo h(int i, IndicatorInfo indicatorInfo);

        void i(int i, Object obj, IndicatorInfo indicatorInfo);

        String j(Context context, int i);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface d {
        void a(IndicatorInfo indicatorInfo);
    }

    public m41(Context context, IndicatorInfo indicatorInfo, c cVar, FragmentManager fragmentManager) {
        this.r = context;
        this.n = (LayoutInflater) context.getSystemService("layout_inflater");
        this.m = indicatorInfo;
        this.o = cVar;
        this.s = fragmentManager;
        this.p = j(context, indicatorInfo);
    }

    public static /* synthetic */ void a(CheckBox checkBox, View view) {
        if (checkBox != null) {
            checkBox.setChecked(!checkBox.isChecked());
        }
    }

    public static /* synthetic */ boolean c(EditText editText, View view, MotionEvent motionEvent) {
        if (editText != null) {
            editText.requestFocus();
            InputMethodManager inputMethodManager = (InputMethodManager) editText.getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(editText, 0);
            }
        }
        return false;
    }

    public static MetaTraderSpinner.a j(Context context, IndicatorInfo indicatorInfo) {
        MetaTraderSpinner.a aVar = new MetaTraderSpinner.a(context, R.layout.record_param_spinner, R.id.param_title);
        aVar.setDropDownViewResource(R.layout.record_param_spinner_dropdown);
        aVar.add(new b(1, context.getString(R.string.apply_close)));
        aVar.add(new b(2, context.getString(R.string.apply_open)));
        aVar.add(new b(3, context.getString(R.string.apply_high)));
        aVar.add(new b(4, context.getString(R.string.apply_low)));
        aVar.add(new b(5, context.getString(R.string.apply_median_price)));
        aVar.add(new b(6, context.getString(R.string.apply_typical_price)));
        aVar.add(new b(7, context.getString(R.string.apply_weighted_close)));
        if (indicatorInfo.canCalculateFromPrevious) {
            aVar.add(new b(8, context.getString(R.string.apply_prev_indicator)));
        }
        if (indicatorInfo.canCalculateFromBase) {
            aVar.add(new b(9, context.getString(R.string.apply_first_indicator)));
        }
        return aVar;
    }

    public static MetaTraderSpinner.a k(Context context) {
        MetaTraderSpinner.a aVar = new MetaTraderSpinner.a(context, R.layout.record_param_spinner, R.id.param_title);
        aVar.setDropDownViewResource(R.layout.record_param_spinner_dropdown);
        aVar.add(context.getString(R.string.pixel_1));
        aVar.add(context.getString(R.string.pixel_2));
        aVar.add(context.getString(R.string.pixel_3));
        aVar.add(context.getString(R.string.pixel_4));
        return aVar;
    }

    private void l(int i) {
        IndicatorInfo.GraphInfo h = this.o.h((i - 1) - q(), this.m);
        if (h != null) {
            v(i, h.width, h.colors[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(int i, int i2) {
        A(i, i2, this.o.h((i - 1) - q(), this.m).colors[0]);
    }

    private b n() {
        for (int i = 0; i < this.p.getCount(); i++) {
            b bVar = (b) this.p.getItem(i);
            if (bVar.a == this.m.apply) {
                return bVar;
            }
        }
        b bVar2 = (b) this.p.getItem(0);
        this.m.apply = bVar2.a;
        return bVar2;
    }

    private int o() {
        return 2;
    }

    private int p() {
        return this.o.b(this.m) + 1;
    }

    private int q() {
        int count = this.o.getCount();
        return count > 0 ? count + 1 : count;
    }

    public static int r(BaseAdapter baseAdapter, IndicatorInfo indicatorInfo) {
        for (int i = 0; i < baseAdapter.getCount(); i++) {
            if (((b) baseAdapter.getItem(i)).a == indicatorInfo.apply) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(int i, View view) {
        l(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(View view) {
        y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(int i, int i2, w20 w20Var, int i3) {
        A(i, i2, i3);
        w20Var.n2();
    }

    private void y() {
        d dVar = this.t;
        if (dVar != null) {
            dVar.a(this.m);
        }
    }

    public void A(int i, int i2, int i3) {
        if (i == 0) {
            return;
        }
        Object obj = this.q.get(i);
        int q = i - (q() + 1);
        IndicatorInfo.GraphInfo h = this.o.h(q, this.m);
        h.width = i2;
        h.colors[0] = i3;
        this.o.c(q, this.m, h);
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length == 2) {
                Object obj2 = objArr[0];
                if (obj2 instanceof Spinner) {
                    Object obj3 = objArr[1];
                    if (obj3 instanceof LineStyleView) {
                        ((Spinner) obj2).setSelection(i2 - 1);
                        ((LineStyleView) obj3).setColor(i3);
                        z();
                        notifyDataSetInvalidated();
                    }
                }
            }
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return q() + p() + o();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        if (q() > 0) {
            if (i == 0) {
                return 0;
            }
            int i2 = i - 1;
            if (i2 < this.o.getCount()) {
                return this.o.getType(i2);
            }
            i = i2 - this.o.getCount();
        }
        if (p() > 0) {
            if (i == 0) {
                return 0;
            }
            if (i < p()) {
                return 3;
            }
            i -= p();
        }
        return i == 0 ? 0 : 8;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(final int r10, android.view.View r11, android.view.ViewGroup r12) {
        /*
            Method dump skipped, instructions count: 595
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m41.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 9;
    }

    public void i() {
        Object valueOf;
        int i = 0;
        for (int i2 = 0; i2 < this.q.size(); i2++) {
            int itemViewType = getItemViewType(i2);
            Object obj = this.q.get(i2);
            if (obj != null) {
                if (itemViewType == 6) {
                    try {
                        if (!(obj instanceof EditText)) {
                            return;
                        } else {
                            valueOf = Double.valueOf(Double.parseDouble(((EditText) obj).getText().toString()));
                        }
                    } catch (NumberFormatException unused) {
                        valueOf = Double.valueOf(0.0d);
                    }
                } else if (itemViewType == 1 || itemViewType == 2) {
                    try {
                        if (!(obj instanceof EditText)) {
                            return;
                        } else {
                            valueOf = Integer.valueOf(Integer.parseInt(((EditText) obj).getText().toString()));
                        }
                    } catch (NumberFormatException unused2) {
                        valueOf = 0;
                    }
                } else if (itemViewType == 7) {
                    if (!(obj instanceof CheckBox)) {
                        return;
                    } else {
                        valueOf = Integer.valueOf(((CheckBox) obj).isChecked() ? 1 : 0);
                    }
                } else if (itemViewType != 5) {
                    if (itemViewType == 4) {
                        if (!(obj instanceof Spinner)) {
                            return;
                        }
                        this.m.apply = ((b) this.p.getItem((int) ((Spinner) obj).getSelectedItemId())).a;
                    } else if (itemViewType == 3) {
                        if (!(obj instanceof Object[])) {
                            return;
                        }
                        Object[] objArr = (Object[]) obj;
                        Object obj2 = objArr[0];
                        if (!(obj2 instanceof Spinner)) {
                            return;
                        }
                        Object obj3 = objArr[1];
                        if (!(obj3 instanceof LineStyleView)) {
                            return;
                        }
                        Spinner spinner = (Spinner) obj2;
                        LineStyleView lineStyleView = (LineStyleView) obj3;
                        int q = (i2 - 1) - q();
                        IndicatorInfo.GraphInfo h = this.o.h(q, this.m);
                        if (h != null) {
                            h.width = ((int) spinner.getSelectedItemId()) + 1;
                            h.colors[0] = lineStyleView.getColor();
                            this.o.c(q, this.m, h);
                        }
                    }
                    valueOf = null;
                } else if (!(obj instanceof Spinner)) {
                    return;
                } else {
                    valueOf = Integer.valueOf((int) ((Spinner) obj).getSelectedItemId());
                }
                if (valueOf != null) {
                    this.o.i(i, valueOf, this.m);
                }
                if (itemViewType != 0) {
                    i++;
                }
            }
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i) {
        return getItemViewType(i) != 0;
    }

    public void v(final int i, final int i2, int i3) {
        final w20 w20Var = new w20();
        w20Var.B2(i3);
        w20Var.A2(this.s, "");
        w20Var.C2(new ColorsPallet.a() { // from class: l41
            @Override // net.metaquotes.metatrader4.ui.indicators.view.ColorsPallet.a
            public final void a(int i4) {
                m41.this.u(i, i2, w20Var, i4);
            }
        });
    }

    public void w() {
        for (int i = 0; i < this.q.size(); i++) {
            int itemViewType = getItemViewType(i);
            Object obj = this.q.get(i);
            if (obj != null) {
                if (itemViewType != 6) {
                    if (itemViewType == 1 || itemViewType == 2) {
                        if (!(obj instanceof EditText)) {
                            return;
                        } else {
                            ((EditText) obj).setText(this.o.d(i - 1, this.m));
                        }
                    } else if (itemViewType == 7) {
                        if (!(obj instanceof CheckBox)) {
                            return;
                        } else {
                            ((CheckBox) obj).setChecked(this.o.e(i + (-1), this.m) != 0);
                        }
                    } else if (itemViewType == 5) {
                        if (!(obj instanceof Spinner)) {
                            return;
                        } else {
                            ((Spinner) obj).setSelection(this.o.f(i - 1, this.m));
                        }
                    } else if (itemViewType == 4) {
                        if (!(obj instanceof Spinner)) {
                            return;
                        }
                        Spinner spinner = (Spinner) obj;
                        spinner.setSelection(r((BaseAdapter) spinner.getAdapter(), this.m));
                    } else if (itemViewType == 3) {
                        if (!(obj instanceof Object[])) {
                            return;
                        }
                        Object[] objArr = (Object[]) obj;
                        Object obj2 = objArr[0];
                        if (!(obj2 instanceof Spinner)) {
                            return;
                        }
                        Object obj3 = objArr[1];
                        if (!(obj3 instanceof LineStyleView)) {
                            return;
                        }
                        Spinner spinner2 = (Spinner) obj2;
                        LineStyleView lineStyleView = (LineStyleView) obj3;
                        IndicatorInfo.GraphInfo h = this.o.h((i - 1) - q(), this.m);
                        if (h != null) {
                            spinner2.setSelection(h.width - 1);
                            lineStyleView.setColor(h.colors[0]);
                        }
                    } else if (itemViewType == 8 && (obj instanceof TextView)) {
                        TextView textView = (TextView) obj;
                        StringBuilder sb = new StringBuilder();
                        for (int i2 = 0; i2 < this.m.levels.size(); i2++) {
                            IndicatorInfo.LevelInfo levelInfo = this.m.levels.get(i2);
                            if (levelInfo != null) {
                                if (i2 > 0) {
                                    sb.append(", ");
                                }
                                sb.append(levelInfo.level);
                            }
                        }
                        textView.setText(sb.toString());
                    }
                } else if (!(obj instanceof EditText)) {
                    return;
                } else {
                    ((EditText) obj).setText(this.o.d(i - 1, this.m));
                }
            }
        }
    }

    public void x(d dVar) {
        this.t = dVar;
    }

    public void z() {
        for (int i = 0; i < this.q.size(); i++) {
            int itemViewType = getItemViewType(i);
            Object obj = this.q.get(i);
            if (obj != null && itemViewType == 3) {
                if (!(obj instanceof Object[])) {
                    return;
                }
                Object[] objArr = (Object[]) obj;
                Object obj2 = objArr[0];
                if (!(obj2 instanceof Spinner)) {
                    return;
                }
                Object obj3 = objArr[1];
                if (!(obj3 instanceof LineStyleView)) {
                    return;
                }
                Spinner spinner = (Spinner) obj2;
                LineStyleView lineStyleView = (LineStyleView) obj3;
                IndicatorInfo.GraphInfo h = this.o.h((i - 1) - q(), this.m);
                if (h != null) {
                    spinner.setSelection(h.width - 1);
                    lineStyleView.setColor(h.colors[0]);
                }
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements AdapterView.OnItemSelectedListener {
        final /* synthetic */ int m;

        a(int i) {
            this.m = i;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
            m41.this.m(this.m, i + 1);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }
}
