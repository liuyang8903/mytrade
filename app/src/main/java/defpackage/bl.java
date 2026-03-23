package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import net.metaquotes.common.ui.RobotoTextView;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.Journal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class bl extends BaseAdapter {
    public static final int[] o = {1, 5, 15, 30, 60, 240, 1440, 10080, 43200};
    private final Context m;
    private boolean n = true;

    public bl(Context context) {
        this.m = context;
    }

    public static int a(String str) {
        if (str == null) {
            return 0;
        }
        String upperCase = str.toUpperCase();
        upperCase.getClass();
        switch (upperCase) {
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return o.length;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return Integer.valueOf(o[i]);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return o[i];
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        StringBuilder sb = new StringBuilder();
        try {
            yn2.m(sb, o[i]);
            if (view == null || !(view instanceof RobotoTextView)) {
                view = new RobotoTextView(this.m);
            }
            RobotoTextView robotoTextView = (RobotoTextView) view;
            robotoTextView.setText(sb.toString());
            robotoTextView.setTextSize(18.0f);
            robotoTextView.setTypeface(ro0.a(3, this.m));
            robotoTextView.setTextColor(this.m.getResources().getColor(R.color.list_header_text));
            robotoTextView.setPadding(15, 15, 15, 15);
            robotoTextView.setGravity(17);
            return view;
        } catch (ArrayIndexOutOfBoundsException unused) {
            Journal.add("Charts", "set period filed[" + i + "]");
            return view;
        }
    }
}
