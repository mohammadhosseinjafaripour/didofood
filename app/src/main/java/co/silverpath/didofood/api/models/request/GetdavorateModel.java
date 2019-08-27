package co.silverpath.didofood.api.models.request;

public class GetdavorateModel {
    int page_number;
    int page_size;

    public GetdavorateModel() {
        this.page_number = page_number;
        this.page_size = page_size;
    }

    public int getPage_number() {
        return page_number;
    }

    public void setPage_number(int page_number) {
        this.page_number = page_number;
    }

    public int getPage_size() {
        return page_size;
    }

    public void setPage_size(int page_size) {
        this.page_size = page_size;
    }
}
