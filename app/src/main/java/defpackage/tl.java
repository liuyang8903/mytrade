package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import net.metaquotes.common.ui.RobotoTextView;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.Journal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class tl extends BaseAdapter {
    public static final int[] o = {1, 5, 15, 30, 60, 240, 1440, 10080, 43200};
    private final Context m;
    private boolean n = true;

    public tl(Context context) {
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
            c03.m(sb, o[i]);
            if (view == null || !(view instanceof RobotoTextView)) {
                view = new RobotoTextView(this.m);
            }
            RobotoTextView robotoTextView = (RobotoTextView) view;
            robotoTextView.setText(sb.toString());
            robotoTextView.setTextSize(18.0f);
            robotoTextView.setTypeface(ms0.a(3, this.m));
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
