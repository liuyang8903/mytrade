package net.metaquotes.metatrader4.ui.indicators;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.f41;
import defpackage.jg2;
import defpackage.v41;
import java.util.ArrayList;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.List;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.IndicatorDescription;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class IndicatorsFragment extends c implements ExpandableListView.OnChildClickListener, ExpandableListView.OnGroupClickListener {
    private a J0;
    jg2 K0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class a extends BaseExpandableListAdapter {
        private final LayoutInflater a;
        private final Object[] b = new Object[4];

        public a(Context context, List list) {
            this.a = (LayoutInflater) context.getSystemService("layout_inflater");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                IndicatorDescription indicatorDescription = (IndicatorDescription) it.next();
                Object[] objArr = this.b;
                int length = objArr.length;
                int i = indicatorDescription.b;
                if (length <= i) {
                    throw new RuntimeException("Invalid groups count");
                }
                if (objArr[i] == null) {
                    objArr[i] = new ArrayList();
                }
                ((List) this.b[indicatorDescription.b]).add(indicatorDescription);
            }
        }

        @Override // android.widget.ExpandableListAdapter
        public Object getChild(int i, int i2) {
            return ((List) this.b[i]).get(i2);
        }

        @Override // android.widget.ExpandableListAdapter
        public long getChildId(int i, int i2) {
            return (i * 100) + i2;
        }

        @Override // android.widget.ExpandableListAdapter
        public View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = this.a.inflate(R.layout.record_indicator, viewGroup, false);
            }
            TextView textView = (TextView) view.findViewById(R.id.name);
            if (textView != null) {
                textView.setText(getChild(i, i2).toString());
            }
            return view;
        }

        @Override // android.widget.ExpandableListAdapter
        public int getChildrenCount(int i) {
            List list = (List) this.b[i];
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        @Override // android.widget.ExpandableListAdapter
        public Object getGroup(int i) {
            if (i == 0) {
                return this.a.getContext().getString(R.string.indicators_group_trend);
            }
            if (i == 1) {
                return this.a.getContext().getString(R.string.indicators_group_oscillators);
            }
            if (i == 2) {
                return this.a.getContext().getString(R.string.indicators_group_volumes);
            }
            if (i != 3) {
                return null;
            }
            return this.a.getContext().getString(R.string.indicators_group_williams);
        }

        @Override // android.widget.ExpandableListAdapter
        public int getGroupCount() {
            return this.b.length;
        }

        @Override // android.widget.ExpandableListAdapter
        public long getGroupId(int i) {
            return i;
        }

        @Override // android.widget.ExpandableListAdapter
        public View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
            Object group;
            if (view == null) {
                view = this.a.inflate(R.layout.record_indicators_group, viewGroup, false);
            }
            TextView textView = (TextView) view.findViewById(R.id.caption);
            if (textView != null && (group = getGroup(i)) != null) {
                textView.setText(group.toString());
            }
            return view;
        }

        @Override // android.widget.ExpandableListAdapter
        public boolean hasStableIds() {
            return true;
        }

        @Override // android.widget.ExpandableListAdapter
        public boolean isChildSelectable(int i, int i2) {
            return true;
        }
    }

    public IndicatorsFragment() {
        super(2);
    }

    public boolean I2(int i, IndicatorDescription indicatorDescription) {
        FragmentActivity H;
        String format;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return false;
        }
        int historyIndicatorCreate = r0.historyIndicatorCreate(i, indicatorDescription.a);
        if (historyIndicatorCreate != 2 && historyIndicatorCreate != 3) {
            if (historyIndicatorCreate != 0) {
                Toast.makeText(H(), "Not supported", 0).show();
                return false;
            }
            NavHostFragment.o2(this).K(R.id.nav_indicator_params, new f41(indicatorDescription.a, i).b());
            return true;
        }
        try {
            H = H();
        } catch (NullPointerException | IllegalFormatException unused) {
        }
        if (H == null) {
            return false;
        }
        if (historyIndicatorCreate == 3) {
            format = String.format(H.getString(R.string.windows_add_limit), 16);
        } else {
            format = String.format(H.getString(R.string.indicator_add_limit), Integer.valueOf(i == 0 ? 31 : 32));
        }
        Toast makeText = Toast.makeText(H(), format, 1);
        if (makeText != null) {
            makeText.show();
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_indicators_list, viewGroup, false);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        A2(R.string.indicators);
        D2();
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        ExpandableListView expandableListView;
        super.n1(view, bundle);
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!r0.historyIndicatorsGet(arrayList) || arrayList.size() == 0 || (expandableListView = (ExpandableListView) view.findViewById(R.id.list)) == null) {
            return;
        }
        net.metaquotes.metatrader4.ui.a.l(expandableListView).c().a();
        a aVar = new a(view.getContext(), arrayList);
        this.J0 = aVar;
        expandableListView.setAdapter(aVar);
        for (int i = 0; i < this.J0.getGroupCount(); i++) {
            expandableListView.expandGroup(i);
        }
        expandableListView.setOnChildClickListener(this);
        expandableListView.setOnGroupClickListener(this);
    }

    @Override // android.widget.ExpandableListView.OnChildClickListener
    public boolean onChildClick(ExpandableListView expandableListView, View view, int i, int i2, long j) {
        return I2(new v41(L()).k(), (IndicatorDescription) this.J0.getChild(i, i2));
    }

    @Override // android.widget.ExpandableListView.OnGroupClickListener
    public boolean onGroupClick(ExpandableListView expandableListView, View view, int i, long j) {
        if (expandableListView == null) {
            return true;
        }
        expandableListView.expandGroup(i);
        return true;
    }

    @Override // defpackage.oc
    protected boolean p2() {
        return false;
    }
}
