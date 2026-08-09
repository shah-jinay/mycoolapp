import { useEffect, useState } from 'react'
import './App.css'


function App() {

  const [jobs, setJobs] = useState([])

  const [companies, setCompanies] = useState([])

  const [loading, setLoading] = useState(true)

  const [error, setError] = useState(null)

  const [saving, setSaving] = useState(false)


  const [companyId, setCompanyId] = useState('')

  const [position, setPosition] = useState('')

  const [status, setStatus] = useState('APPLIED')


  useEffect(() => {

    async function loadData() {

      try {

        const [
          jobsResponse,
          companiesResponse
        ] = await Promise.all([

          fetch(
              '/jobs?page=0&size=20&sortBy=id&direction=asc'
          ),

          fetch('/companies')
        ])


        if (!jobsResponse.ok) {
          throw new Error('Could not load jobs')
        }


        if (!companiesResponse.ok) {
          throw new Error('Could not load companies')
        }


        const jobsData =
            await jobsResponse.json()


        const companiesData =
            await companiesResponse.json()


        setJobs(
            jobsData.jobs
        )


        setCompanies(
            companiesData
        )


      } catch (error) {

        setError(
            error.message
        )

      } finally {

        setLoading(false)
      }
    }


    loadData()

  }, [])


  async function handleSubmit(event) {

    event.preventDefault()


    if (!companyId) {

      setError(
          'Please select a company'
      )

      return
    }


    if (!position.trim()) {

      setError(
          'Please enter a position'
      )

      return
    }


    try {

      setSaving(true)

      setError(null)


      const response =
          await fetch(
              '/jobs',
              {

                method: 'POST',

                headers: {
                  'Content-Type':
                      'application/json',
                },

                body: JSON.stringify({

                  companyId:
                      Number(companyId),

                  position:
                  position,

                  status:
                  status,
                }),
              }
          )


      if (!response.ok) {

        throw new Error(
            'Could not create job'
        )
      }


      const createdJob =
          await response.json()


      setJobs(
          previousJobs => [
            ...previousJobs,
            createdJob
          ]
      )


      setCompanyId('')

      setPosition('')

      setStatus('APPLIED')


    } catch (error) {

      setError(
          error.message
      )

    } finally {

      setSaving(false)
    }
  }


  if (loading) {

    return (
        <div className="message">
          Loading application...
        </div>
    )
  }


  return (

      <div className="app">


        <header>

          <h1>
            Job Application Tracker
          </h1>

          <p>
            Track your job applications
            in one place.
          </p>

        </header>


        <main>


          <section className="form-section">

            <h2>
              Add Application
            </h2>


            {companies.length === 0 && (

                <p className="warning">
                  No companies exist yet.
                  Create a company first.
                </p>

            )}


            <form
                onSubmit={handleSubmit}
                className="job-form"
            >


              <div className="form-group">

                <label htmlFor="company">
                  Company
                </label>


                <select
                    id="company"

                    value={companyId}

                    onChange={(event) =>
                        setCompanyId(
                            event.target.value
                        )
                    }

                    disabled={
                        companies.length === 0
                    }
                >

                  <option value="">
                    Select a company
                  </option>


                  {companies.map(
                      (company) => (

                          <option
                              key={company.id}
                              value={company.id}
                          >

                            {company.name}

                          </option>

                      )
                  )}

                </select>

              </div>


              <div className="form-group">

                <label htmlFor="position">
                  Position
                </label>


                <input
                    id="position"

                    type="text"

                    placeholder="Software Engineer"

                    value={position}

                    onChange={(event) =>
                        setPosition(
                            event.target.value
                        )
                    }
                />

              </div>


              <div className="form-group">

                <label htmlFor="status">
                  Status
                </label>


                <select
                    id="status"

                    value={status}

                    onChange={(event) =>
                        setStatus(
                            event.target.value
                        )
                    }
                >

                  <option value="APPLIED">
                    APPLIED
                  </option>

                  <option value="INTERVIEW">
                    INTERVIEW
                  </option>

                  <option value="OFFER">
                    OFFER
                  </option>

                  <option value="REJECTED">
                    REJECTED
                  </option>

                  <option value="WITHDRAWN">
                    WITHDRAWN
                  </option>

                </select>

              </div>


              <button
                  type="submit"

                  disabled={
                      saving ||
                      companies.length === 0
                  }
              >

                {
                  saving
                      ? 'Adding...'
                      : 'Add Job'
                }

              </button>

            </form>


            {error && (

                <p className="error">
                  {error}
                </p>

            )}

          </section>


          <section>

            <div className="section-heading">

              <h2>
                My Applications
              </h2>

              <span>
              {jobs.length} jobs
            </span>

            </div>


            {
              jobs.length === 0
                  ? (

                      <p>
                        No job applications yet.
                      </p>

                  )
                  : (

                      <div className="job-list">

                        {jobs.map(
                            (job) => (

                                <div
                                    className="job-card"
                                    key={job.id}
                                >

                                  <div>

                                    <h3>
                                      {job.position}
                                    </h3>

                                    <p>
                                      {job.companyName}
                                    </p>

                                  </div>


                                  <span className="status">
                          {job.status}
                        </span>

                                </div>

                            )
                        )}

                      </div>

                  )
            }

          </section>


        </main>

      </div>
  )
}


export default App