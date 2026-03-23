package defpackage;

import android.widget.ListView;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class g71 extends da {
    private final ListView E;

    public g71(ListView listView) {
        super(listView);
        this.E = listView;
    }

    @Override // defpackage.da
    public boolean a(int i) {
        return false;
    }

    @Override // defpackage.da
    public boolean b(int i) {
        ListView listView = this.E;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i2 = firstVisiblePosition + childCount;
        if (i > 0) {
            if (i2 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (i >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.da
    public void j(int i, int i2) {
        this.E.scrollListBy(i2);
    }
}
