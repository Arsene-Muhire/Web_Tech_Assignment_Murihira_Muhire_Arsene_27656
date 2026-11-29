import { useEffect, useState } from 'react'
import axios from 'axios'
import LibraryButton from './LibraryButton'

function OfficeList() {

    const [offices, setOffices] = useState([]);
    const [search, setSearch] = useState("");
    const [loading, setLoading] = useState(true);

    function errorMessage(error) {
        return "This is the error: " + error.message +
            (error.response ? " - " + JSON.stringify(error.response.data) : "");
    }

    useEffect(() => {
        axios.get("/api/office/all")
            .then(response => setOffices(response.data))
            .catch(error => alert(errorMessage(error)))
            .finally(() => setLoading(false));
    }, []);

    async function deleteOffice(office) {
        if (!window.confirm("Delete office " + office.name + " (" + office.officeNumber + ")?")) {
            return;
        }
        try {
            const response = await axios.delete("/api/office/delete/" + office.id);
            if (response.status == 200) {
                setOffices(offices.filter(o => o.id !== office.id));
            } else {
                alert("Office is not deleted");
            }
        } catch (error) {
            alert(errorMessage(error));
        }
    }

    // search by office name OR office number (case-insensitive, partial match)
    const term = search.trim().toLowerCase();
    const filteredOffices = offices.filter(o =>
        String(o.name).toLowerCase().includes(term) ||
        String(o.officeNumber).toLowerCase().includes(term)
    );

    return (
        <div>
            <h1>OFFICES</h1>

            <div>
                <label>SEARCH : </label>
                <input type="text"
                    placeholder="Office name or number"
                    value={search}
                    onChange={e => setSearch(e.target.value)} />
            </div>

            <br />

            <table border="1" cellPadding="8" style={{ margin: "0 auto", borderCollapse: "collapse" }}>
                <thead>
                    <tr>
                        <th>Office Number</th>
                        <th>Office Name</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    {loading ? (
                        <tr><td colSpan="3">Loading...</td></tr>
                    ) : filteredOffices.length === 0 ? (
                        <tr><td colSpan="3">No offices found</td></tr>
                    ) : (
                        filteredOffices.map(office => (
                            <tr key={office.id}>
                                <td>{office.officeNumber}</td>
                                <td>{office.name}</td>
                                <td>
                                    {/* Update will be implemented in the next class */}
                                    <LibraryButton buttonLabel="Update" buttonAction={() => { }} />
                                    <LibraryButton buttonLabel="Delete" buttonAction={() => deleteOffice(office)} />
                                </td>
                            </tr>
                        ))
                    )}
                </tbody>
            </table>
        </div>
    )
}

export default OfficeList
