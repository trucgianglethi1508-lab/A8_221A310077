package vn.edu.vhu.ltdd.a8fragment;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/** NC2: ViewModel dùng chung giữa các Fragment để giữ trạng thái khi chuyển tab. */
public class NewsViewModel extends ViewModel {
    private final MutableLiveData<String> tinDaDoc = new MutableLiveData<>();

    public LiveData<String> getTinDaDoc() {
        return tinDaDoc;
    }

    public void setTinDaDoc(String tieuDe) {
        tinDaDoc.setValue(tieuDe);
    }
}
