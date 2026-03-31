package defpackage;

import android.widget.ListView;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class kc1 extends ia {
    private final ListView E;

    public kc1(ListView listView) {
        super(listView);
        this.E = listView;
    }

    @Override // defpackage.ia
    public boolean a(int i) {
        return false;
    }

    @Override // defpackage.ia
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

    @Override // defpackage.ia
    public void j(int i, int i2) {
        this.E.scrollListBy(i2);
    }
}
